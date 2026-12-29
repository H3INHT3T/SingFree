package org.openktv.room.data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.net.Uri
import org.openktv.room.model.MenuCategory
import org.openktv.room.model.MenuItem
import org.openktv.room.model.Song
import org.openktv.room.model.SongCategory
import org.openktv.room.model.SongLanguage
import org.openktv.room.model.UnitTier
import java.io.File
import java.io.FileOutputStream

data class ImportedDatabaseResult(
    val songs: List<Song> = emptyList(),
    val menuItems: List<MenuItem> = emptyList(),
    val summaryMessage: String
)

/**
 * Persistent on-device SQLite storage for song play history, popular rankings,
 * free local saved songs, and optional import of external `.db3` / `.sqlite`
 * KTV songbook (`MainSearch`) and F&B menu (`MainItemList`) databases.
 */
class LocalDatabaseManager(private val appContext: Context) :
    SQLiteOpenHelper(appContext, "singfree_room.db", null, 2) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS history (
                song_id TEXT PRIMARY KEY,
                song_code TEXT NOT NULL,
                language TEXT NOT NULL,
                play_count INTEGER NOT NULL DEFAULT 1,
                last_played_ms INTEGER NOT NULL
            )
            """.trimIndent()
        )
        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS saved_favorites (
                song_id TEXT PRIMARY KEY
            )
            """.trimIndent()
        )
        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS room_prefs (
                pref_key TEXT PRIMARY KEY,
                pref_val TEXT NOT NULL
            )
            """.trimIndent()
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        if (oldVersion < 2) {
            db.execSQL("CREATE TABLE IF NOT EXISTS saved_favorites (song_id TEXT PRIMARY KEY)")
            runCatching {
                db.execSQL("INSERT OR IGNORE INTO saved_favorites (song_id) SELECT DISTINCT song_id FROM member_favorites")
                db.execSQL("DROP TABLE IF EXISTS member_favorites")
                db.execSQL("DELETE FROM room_prefs WHERE pref_key IN ('member_code', 'member_name')")
            }
        }
    }

    fun recordSongPlay(song: Song) {
        runCatching {
            val db = writableDatabase
            val currentCount = db.rawQuery(
                "SELECT play_count FROM history WHERE song_id = ?",
                arrayOf(song.id)
            ).use { cursor ->
                if (cursor.moveToFirst()) cursor.getInt(0) else 0
            }
            val values = ContentValues().apply {
                put("song_id", song.id)
                put("song_code", song.code)
                put("language", song.language.name)
                put("play_count", currentCount + 1)
                put("last_played_ms", System.currentTimeMillis())
            }
            db.insertWithOnConflict("history", null, values, SQLiteDatabase.CONFLICT_REPLACE)
        }
    }

    fun loadPlayCounts(): Map<String, Int> = runCatching {
        val result = mutableMapOf<String, Int>()
        readableDatabase.rawQuery(
            "SELECT song_id, play_count FROM history ORDER BY play_count DESC LIMIT 200",
            null
        ).use { cursor ->
            while (cursor.moveToNext()) {
                result[cursor.getString(0)] = cursor.getInt(1)
            }
        }
        result
    }.getOrDefault(emptyMap())

    fun loadRecentHistoryIds(): List<String> = runCatching {
        val list = mutableListOf<String>()
        readableDatabase.rawQuery(
            "SELECT song_id FROM history ORDER BY last_played_ms DESC LIMIT 50",
            null
        ).use { cursor ->
            while (cursor.moveToNext()) {
                list.add(cursor.getString(0))
            }
        }
        list
    }.getOrDefault(emptyList())

    fun saveFavorites(songIds: Set<String>) {
        runCatching {
            val db = writableDatabase
            db.beginTransaction()
            try {
                db.delete("saved_favorites", null, null)
                songIds.forEach { songId ->
                    val cv = ContentValues().apply {
                        put("song_id", songId)
                    }
                    db.insert("saved_favorites", null, cv)
                }
                db.setTransactionSuccessful()
            } finally {
                db.endTransaction()
            }
        }
    }

    fun loadFavorites(): Set<String>? = runCatching {
        val set = mutableSetOf<String>()
        readableDatabase.rawQuery(
            "SELECT song_id FROM saved_favorites",
            null
        ).use { cursor ->
            while (cursor.moveToNext()) {
                set.add(cursor.getString(0))
            }
        }
        if (set.isEmpty()) null else set
    }.getOrNull()

    fun savePref(key: String, value: String) {
        runCatching {
            val cv = ContentValues().apply {
                put("pref_key", key)
                put("pref_val", value)
            }
            writableDatabase.insertWithOnConflict("room_prefs", null, cv, SQLiteDatabase.CONFLICT_REPLACE)
        }
    }

    fun loadPref(key: String): String? = runCatching {
        readableDatabase.rawQuery(
            "SELECT pref_val FROM room_prefs WHERE pref_key = ?",
            arrayOf(key)
        ).use { cursor ->
            if (cursor.moveToFirst()) cursor.getString(0) else null
        }
    }.getOrNull()

    fun importFromUri(uri: Uri): ImportedDatabaseResult {
        val tempFile = File(appContext.cacheDir, "imported_catalog_${System.currentTimeMillis()}.db3")
        return try {
            appContext.contentResolver.openInputStream(uri)?.use { input ->
                FileOutputStream(tempFile).use { output -> input.copyTo(output) }
            } ?: return ImportedDatabaseResult(summaryMessage = "Could not open selected database file.")

            importFromFile(tempFile)
        } catch (e: Exception) {
            ImportedDatabaseResult(summaryMessage = "Import failed: ${e.message ?: "unsupported SQLite schema"}")
        } finally {
            tempFile.delete()
        }
    }

    fun scanStandardTabletFolder(): ImportedDatabaseResult {
        val candidates = listOf(
            File("/sdcard/MI7Droid/Database/Song/MI7SongDatabase.db3"),
            File("/sdcard/MI7Droid/DATABASE/Song/MI7SongDatabase.db3"),
            File("/sdcard/MI7Droid/Database/FoodDrink/FDMenu.db3")
        ).filter { it.exists() && it.canRead() }

        if (candidates.isEmpty()) {
            return ImportedDatabaseResult(
                summaryMessage = "No unencrypted .db3 files found in /sdcard/MI7Droid/Database/. Use Import .db3 File to select from storage."
            )
        }

        val allSongs = mutableListOf<Song>()
        val allMenus = mutableListOf<MenuItem>()
        candidates.forEach { file ->
            val res = importFromFile(file)
            allSongs += res.songs
            allMenus += res.menuItems
        }
        return ImportedDatabaseResult(
            songs = allSongs,
            menuItems = allMenus,
            summaryMessage = "Loaded ${allSongs.size} songs and ${allMenus.size} menu items from /MI7Droid/Database."
        )
    }

    fun importFromFile(dbFile: File): ImportedDatabaseResult {
        if (!dbFile.exists()) {
            return ImportedDatabaseResult(summaryMessage = "Database file not found: ${dbFile.name}")
        }
        return try {
            SQLiteDatabase.openDatabase(dbFile.absolutePath, null, SQLiteDatabase.OPEN_READONLY).use { extDb ->
                val tables = mutableSetOf<String>()
                extDb.rawQuery("SELECT name FROM sqlite_master WHERE type='table'", null).use { c ->
                    while (c.moveToNext()) tables.add(c.getString(0))
                }

                val importedSongs = mutableListOf<Song>()
                val importedMenus = mutableListOf<MenuItem>()

                if (tables.any { it.equals("MainSearch", ignoreCase = true) }) {
                    val artistMap = mutableMapOf<Int, String>()
                    tables.firstOrNull { it.startsWith("MainArtist", ignoreCase = true) }?.let { artistTable ->
                        runCatching {
                            extDb.rawQuery("SELECT No, Name FROM $artistTable LIMIT 10000", null).use { c ->
                                while (c.moveToNext()) {
                                    artistMap[c.getInt(0)] = c.getString(1) ?: "Unknown Artist"
                                }
                            }
                        }
                    }

                    extDb.rawQuery("SELECT * FROM MainSearch LIMIT 5000", null).use { c ->
                        val noIdx = c.getColumnIndex("No")
                        val nameIdx = c.getColumnIndex("Name")
                        val abbrIdx = c.getColumnIndex("TitleAbbr")
                        val langIdx = c.getColumnIndex("Language")
                        val artist1Idx = c.getColumnIndex("ArtistID1")
                        val artist2Idx = c.getColumnIndex("ArtistID2")

                        while (c.moveToNext() && noIdx >= 0 && nameIdx >= 0) {
                            val no = c.getInt(noIdx)
                            val title = c.getString(nameIdx)?.trim().orEmpty()
                            if (title.isEmpty()) continue
                            val abbr = if (abbrIdx >= 0) c.getString(abbrIdx)?.trim().orEmpty() else ""
                            val langCode = if (langIdx >= 0) c.getInt(langIdx) else 1
                            val a1 = if (artist1Idx >= 0) artistMap[c.getInt(artist1Idx)] ?: "KTV Artist" else "KTV Artist"
                            val a2Id = if (artist2Idx >= 0 && !c.isNull(artist2Idx)) c.getInt(artist2Idx) else 0
                            val a2 = if (a2Id > 0) artistMap[a2Id] else null
                            val fullArtist = if (!a2.isNullOrBlank()) "$a1 & $a2" else a1

                            importedSongs += Song(
                                id = "db-$no",
                                code = no.toString().padStart(5, '0'),
                                title = title,
                                subtitle = "Imported KTV Catalog",
                                artist = fullArtist,
                                abbreviation = abbr.ifEmpty { deriveAbbreviation(title) },
                                language = mapLanguageId(langCode),
                                category = if (a2 != null) SongCategory.DUETS else SongCategory.POPULAR,
                                durationSec = 240,
                                popularityScore = 85,
                                isDuet = a2 != null
                            )
                        }
                    }
                }

                if (tables.any { it.equals("MainItemList", ignoreCase = true) }) {
                    val units = mutableMapOf<Int, String>()
                    if (tables.any { it.equals("UnitList", ignoreCase = true) }) {
                        runCatching {
                            extDb.rawQuery("SELECT ID, Name FROM UnitList", null).use { c ->
                                while (c.moveToNext()) units[c.getInt(0)] = c.getString(1) ?: "Portion"
                            }
                        }
                    }

                    extDb.rawQuery("SELECT * FROM MainItemList LIMIT 1000", null).use { c ->
                        val idIdx = c.getColumnIndex("ID")
                        val nameIdx = c.getColumnIndex("Name")
                        val nameEngIdx = c.getColumnIndex("Name_Eng")
                        val nameChiIdx = c.getColumnIndex("Name_Chi")
                        val u1Idx = c.getColumnIndex("Unit1")
                        val p1Idx = c.getColumnIndex("Price1")
                        val u2Idx = c.getColumnIndex("Unit2")
                        val p2Idx = c.getColumnIndex("Price2")
                        val u3Idx = c.getColumnIndex("Unit3")
                        val p3Idx = c.getColumnIndex("Price3")
                        val discIdx = c.getColumnIndex("Discount")

                        while (c.moveToNext() && idIdx >= 0) {
                            val id = c.getInt(idIdx)
                            val nameMm = if (nameIdx >= 0) c.getString(nameIdx).orEmpty() else ""
                            val nameEn = if (nameEngIdx >= 0) c.getString(nameEngIdx).orEmpty().ifBlank { nameMm } else nameMm
                            val nameZh = if (nameChiIdx >= 0) c.getString(nameChiIdx).orEmpty().ifBlank { nameEn } else nameEn
                            if (nameEn.isBlank()) continue

                            val tiers = mutableListOf<UnitTier>()
                            if (p1Idx >= 0 && c.getInt(p1Idx) > 0) {
                                val uLabel = if (u1Idx >= 0) units[c.getInt(u1Idx)] ?: "Regular" else "Regular"
                                tiers += UnitTier(uLabel, uLabel, uLabel, c.getInt(p1Idx))
                            }
                            if (p2Idx >= 0 && c.getInt(p2Idx) > 0) {
                                val uLabel = if (u2Idx >= 0) units[c.getInt(u2Idx)] ?: "Medium" else "Medium"
                                tiers += UnitTier(uLabel, uLabel, uLabel, c.getInt(p2Idx))
                            }
                            if (p3Idx >= 0 && c.getInt(p3Idx) > 0) {
                                val uLabel = if (u3Idx >= 0) units[c.getInt(u3Idx)] ?: "Large" else "Large"
                                tiers += UnitTier(uLabel, uLabel, uLabel, c.getInt(p3Idx))
                            }
                            if (tiers.isEmpty()) {
                                tiers += UnitTier("Standard", "ပုံမှန်", "标准", 5000)
                            }

                            importedMenus += MenuItem(
                                id = "dbm-$id",
                                code = "M$id",
                                nameEn = nameEn,
                                nameMm = nameMm.ifBlank { nameEn },
                                nameZh = nameZh,
                                category = MenuCategory.SNACKS,
                                descriptionEn = "Imported venue menu item",
                                tiers = tiers,
                                discountPercent = if (discIdx >= 0) c.getInt(discIdx).coerceIn(0, 90) else 0
                            )
                        }
                    }
                }

                val summary = when {
                    importedSongs.isNotEmpty() || importedMenus.isNotEmpty() ->
                        "Imported ${importedSongs.size} songs and ${importedMenus.size} menu items from ${dbFile.name}."
                    else ->
                        "Opened ${dbFile.name}, but no MainSearch or MainItemList tables were found (SQLCipher-encrypted .db3 files require decryption first)."
                }
                ImportedDatabaseResult(songs = importedSongs, menuItems = importedMenus, summaryMessage = summary)
            }
        } catch (e: Exception) {
            ImportedDatabaseResult(
                summaryMessage = "Could not read ${dbFile.name}: file may be SQLCipher-encrypted (${e.message ?: "SQLite error"})."
            )
        }
    }

    private fun mapLanguageId(id: Int): SongLanguage = when (id) {
        1 -> SongLanguage.MYANMAR
        2 -> SongLanguage.ENGLISH
        3 -> SongLanguage.CHINESE
        4 -> SongLanguage.SHAN
        5 -> SongLanguage.THAI
        6 -> SongLanguage.KOREAN
        7 -> SongLanguage.JAPANESE
        else -> SongLanguage.MYANMAR
    }

    companion object {
        fun deriveAbbreviation(title: String): String =
            title.split(" ", "(", ")", "-", "·")
                .mapNotNull { token -> token.firstOrNull { it.isLetterOrDigit() }?.uppercaseChar() }
                .take(6)
                .joinToString("")
    }
}
