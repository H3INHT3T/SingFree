package org.singfree.app

import android.database.sqlite.SQLiteDatabase
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.unit.Density
import com.github.takahirom.roborazzi.captureRoboImage
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.singfree.app.data.LocalDatabaseManager
import org.singfree.app.model.ArtistCategory
import org.singfree.app.model.LightingPreset
import org.singfree.app.model.QueuePaneTab
import org.singfree.app.model.RoomDestination
import org.singfree.app.model.SongCategory
import org.singfree.app.model.SongLanguage
import org.singfree.app.model.VocalChannelMode
import org.singfree.app.ui.SingFreeApp
import org.singfree.app.ui.RoomViewModel
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import java.io.File

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class SingFreeVerificationTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val reviewDir = File("build/reports/roborazzi").apply { mkdirs() }

    @Test
    @Config(sdk = [34], qualifiers = "w1280dp-h800dp-land-mdpi")
    fun captureTabletDarkSongbook() {
        val vm = RoomViewModel(enableRealtimeTicker = false)
        composeRule.setContent {
            SingFreeApp(roomViewModel = vm, attachLocalSqlite = false)
        }
        composeRule.waitForIdle()
        composeRule.onRoot().captureRoboImage(File(reviewDir, "tablet.png").absolutePath)
    }

    @Test
    @Config(sdk = [34], qualifiers = "w1280dp-h800dp-land-mdpi")
    fun captureTabletLightSongbook() {
        val vm = RoomViewModel(enableRealtimeTicker = false).apply {
            toggleDarkTheme()
        }
        composeRule.setContent {
            SingFreeApp(roomViewModel = vm, attachLocalSqlite = false)
        }
        composeRule.waitForIdle()
        composeRule.onRoot().captureRoboImage(File(reviewDir, "tablet-light.png").absolutePath)
    }

    @Test
    @Config(sdk = [34], qualifiers = "w1280dp-h800dp-land-mdpi")
    fun captureTabletArtistsAndHistory() {
        val vm = RoomViewModel(enableRealtimeTicker = false).apply {
            setDestination(RoomDestination.ARTISTS)
            setQueuePaneTab(QueuePaneTab.HISTORY_POPULAR)
        }
        composeRule.setContent {
            SingFreeApp(roomViewModel = vm, attachLocalSqlite = false)
        }
        composeRule.waitForIdle()
        composeRule.onRoot().captureRoboImage(File(reviewDir, "tablet-artists.png").absolutePath)
    }

    @Test
    @Config(sdk = [34], qualifiers = "w1280dp-h800dp-land-mdpi")
    fun captureTabletFoodMenuAndTray() {
        val vm = RoomViewModel(enableRealtimeTicker = false).apply {
            setDestination(RoomDestination.MENU)
            addToCart(uiState.value.menuItems.first(), 0)
            addToCart(uiState.value.menuItems[1], 1)
        }
        composeRule.setContent {
            SingFreeApp(roomViewModel = vm, attachLocalSqlite = false)
        }
        composeRule.waitForIdle()
        composeRule.onRoot().captureRoboImage(File(reviewDir, "tablet-menu.png").absolutePath)
    }

    @Test
    @Config(sdk = [34], qualifiers = "w1280dp-h800dp-land-mdpi")
    fun captureTabletLightingScene() {
        val vm = RoomViewModel(enableRealtimeTicker = false).apply {
            setDestination(RoomDestination.LIGHTING)
        }
        composeRule.setContent {
            SingFreeApp(roomViewModel = vm, attachLocalSqlite = false)
        }
        composeRule.waitForIdle()
        composeRule.onRoot().captureRoboImage(File(reviewDir, "tablet-lighting.png").absolutePath)
    }

    @Test
    @Config(sdk = [34], qualifiers = "w1280dp-h800dp-land-mdpi")
    fun captureTabletRoomAndDatabase() {
        val vm = RoomViewModel(enableRealtimeTicker = false).apply {
            setDestination(RoomDestination.ROOM)
        }
        composeRule.setContent {
            SingFreeApp(roomViewModel = vm, attachLocalSqlite = false)
        }
        composeRule.waitForIdle()
        composeRule.onRoot().captureRoboImage(File(reviewDir, "tablet-room.png").absolutePath)
    }

    @Test
    @Config(sdk = [34], qualifiers = "w412dp-h915dp-port-xhdpi")
    fun capturePhoneDark() {
        val vm = RoomViewModel(enableRealtimeTicker = false)
        composeRule.setContent {
            SingFreeApp(roomViewModel = vm, attachLocalSqlite = false)
        }
        composeRule.waitForIdle()
        composeRule.onRoot().captureRoboImage(File(reviewDir, "phone.png").absolutePath)
    }

    @Test
    @Config(sdk = [34], qualifiers = "w412dp-h915dp-port-xhdpi")
    fun capturePhoneFontScale130() {
        val vm = RoomViewModel(enableRealtimeTicker = false)
        composeRule.setContent {
            val base = LocalDensity.current
            CompositionLocalProvider(LocalDensity provides Density(base.density, fontScale = 1.3f)) {
                SingFreeApp(roomViewModel = vm, attachLocalSqlite = false)
            }
        }
        composeRule.waitForIdle()
        composeRule.onRoot().captureRoboImage(File(reviewDir, "phone-fontscale.png").absolutePath)
    }

    @Test
    @Config(sdk = [34], qualifiers = "w412dp-h915dp-port-xhdpi")
    fun capturePhoneRoomFontScale130() {
        val vm = RoomViewModel(enableRealtimeTicker = false).apply {
            setDestination(RoomDestination.ROOM)
        }
        composeRule.setContent {
            val base = LocalDensity.current
            CompositionLocalProvider(LocalDensity provides Density(base.density, fontScale = 1.3f)) {
                SingFreeApp(roomViewModel = vm, attachLocalSqlite = false)
            }
        }
        composeRule.waitForIdle()
        composeRule.onRoot().captureRoboImage(File(reviewDir, "phone-room-fontscale.png").absolutePath)
    }

    @Test
    @Config(sdk = [34])
    fun verifyOriginalApkFunctionalParityEndToEnd() {
        val appContext = RuntimeEnvironment.getApplication()
        val dbManager = LocalDatabaseManager(appContext)
        val vm = RoomViewModel(enableRealtimeTicker = false, localDb = dbManager)

        // 1. Search by 5-digit code, initial abbreviation (TitleAbbr), handwriting append, language & category
        vm.updateSearchQuery("10482")
        assertEquals(1, vm.uiState.value.filteredSongs.size)
        assertEquals("s-10482", vm.uiState.value.filteredSongs.first().id)

        vm.updateSearchQuery("CLAH")
        assertEquals(1, vm.uiState.value.filteredSongs.size)
        assertEquals("20914", vm.uiState.value.filteredSongs.first().code)

        vm.updateSearchQuery("")
        vm.appendHandwritingToken("မန္တလေး")
        assertTrue(vm.uiState.value.filteredSongs.any { it.code == "10482" })

        vm.updateSearchQuery("")
        vm.selectSongLanguage(SongLanguage.SHAN)
        assertEquals(1, vm.uiState.value.filteredSongs.size)
        vm.selectSongLanguage(SongLanguage.ALL)

        vm.selectSongCategory(SongCategory.THINGYAN)
        assertTrue(vm.uiState.value.filteredSongs.all { it.category == SongCategory.THINGYAN })
        vm.selectSongCategory(SongCategory.ALL)

        vm.selectInitialLetter("G")
        assertTrue(vm.uiState.value.filteredSongs.all { it.abbreviation.startsWith("G") || it.title.startsWith("G") })
        vm.selectInitialLetter(null)

        // 2. Artist & Album browse filters
        vm.selectArtistCategory(ArtistCategory.ALBUMS)
        assertTrue(vm.uiState.value.artists.isNotEmpty())
        assertTrue(vm.uiState.value.artists.all { it.category == ArtistCategory.ALBUMS })
        vm.selectArtistCategory(ArtistCategory.FEMALE)
        assertTrue(vm.uiState.value.artists.all { it.category == ArtistCategory.FEMALE })

        // 3. MV Video Preview request & release
        val sampleSong = vm.uiState.value.catalog[5]
        vm.openVideoPreview(sampleSong)
        assertNotNull(vm.uiState.value.previewingSong)
        vm.closeVideoPreview()
        assertNull(vm.uiState.value.previewingSong)

        // 4. Playlist Queue, Priority Top, History recording on Skip, and Clear Queue
        val initialQueueCount = vm.uiState.value.queue.size
        vm.queueSong(sampleSong, priorityTop = true)
        assertEquals(initialQueueCount + 1, vm.uiState.value.queue.size)
        assertEquals(sampleSong.id, vm.uiState.value.queue.first().song.id)

        val finishedBeforeSkip = vm.uiState.value.playback.currentSong
        vm.skipNext()
        assertEquals(sampleSong.id, vm.uiState.value.playback.currentSong.id)
        assertTrue(vm.uiState.value.history.any { it.song.id == finishedBeforeSkip.id })

        vm.setQueuePaneTab(QueuePaneTab.HISTORY_POPULAR)
        assertEquals(QueuePaneTab.HISTORY_POPULAR, vm.uiState.value.queuePaneTab)

        vm.clearQueue()
        assertTrue(vm.uiState.value.queue.isEmpty())

        // 5. Audio Transport: 4-mode Vocal Channel, Pitch -6..+6, Mute, and 5-Band Graphic EQ
        vm.setVocalChannelMode(VocalChannelMode.LEFT_CH)
        assertEquals(VocalChannelMode.LEFT_CH, vm.uiState.value.playback.vocalChannel)
        vm.adjustPitch(4)
        assertEquals(4, vm.uiState.value.playback.pitchSemitones)
        vm.adjustPitch(10)
        assertEquals(6, vm.uiState.value.playback.pitchSemitones)
        vm.resetPitch()
        assertEquals(0, vm.uiState.value.playback.pitchSemitones)
        vm.toggleMute()
        assertTrue(vm.uiState.value.playback.isMuted)
        vm.toggleMute()
        assertFalse(vm.uiState.value.playback.isMuted)
        vm.setEqBandGain(2, 7)
        assertEquals(7, vm.uiState.value.playback.eqBandsDb[2])

        // 6. Food & Drink Menu Search, 3-Tier Discount Pricing, EasyCashier Order & Bill Request
        vm.updateMenuSearchQuery("Pomelo")
        assertEquals(2, vm.uiState.value.filteredMenu.size) // Mint Cooler + Tropical Fruit Board (pomelo)
        vm.updateMenuSearchQuery("F101")
        assertEquals(1, vm.uiState.value.filteredMenu.size)
        val specialDrink = vm.uiState.value.filteredMenu.first()
        vm.addToCart(specialDrink, tierIndex = 0)
        assertEquals(5850, vm.uiState.value.cartSubtotalMmk)
        val ordersBefore = vm.uiState.value.submittedOrders.size
        vm.submitCartOrder()
        assertTrue(vm.uiState.value.cart.isEmpty())
        assertEquals(ordersBefore + 1, vm.uiState.value.submittedOrders.size)
        vm.requestRoomBill()
        assertTrue(vm.uiState.value.billRequested)

        // 7. 5-Channel Lighting Outputs (Output_1..Output_5), Scenes & RGB
        assertEquals(5, vm.uiState.value.lightZones.size)
        vm.applyLightingPreset(LightingPreset.PARTY_PULSE)
        assertTrue(vm.uiState.value.lightZones.first { it.outputKey == "Output_1" }.isEnabled)
        vm.toggleLightZone("z-flash")
        assertFalse(vm.uiState.value.lightZones.first { it.outputKey == "Output_1" }.isEnabled)
        vm.selectRgbSwatch("amber")
        assertEquals("amber", vm.uiState.value.selectedRgbId)

        // 8. Free On-Device Saved Songs (Zero Accounts / Zero Memberships) & External .db3 SQLite Catalog Importer
        vm.queueAllSavedSongs()
        assertTrue(vm.uiState.value.queue.size >= 2)
        vm.toggleFavoriteSong("s-30519")
        assertTrue(vm.uiState.value.favoriteSongIds.contains("s-30519"))
        vm.clearSavedSongs()
        assertTrue(vm.uiState.value.favoriteSongIds.isEmpty())

        val tempDbFile = File(appContext.cacheDir, "test_mi7_catalog.db3")
        if (tempDbFile.exists()) tempDbFile.delete()
        SQLiteDatabase.openOrCreateDatabase(tempDbFile, null).use { sql ->
            sql.execSQL("CREATE TABLE MainArtist_Myan (No INTEGER PRIMARY KEY, Name TEXT)")
            sql.execSQL("INSERT INTO MainArtist_Myan (No, Name) VALUES (10, 'Htoo Eain Thin Demo'), (11, 'May Sweet Demo')")
            sql.execSQL("CREATE TABLE MainSearch (No INTEGER PRIMARY KEY, Name TEXT, TitleAbbr TEXT, Language INTEGER, ArtistID1 INTEGER, ArtistID2 INTEGER)")
            sql.execSQL("INSERT INTO MainSearch VALUES (90101, 'ကြယ်တွေစုံတဲ့ည (Starry Night)', 'SN', 1, 10, 11)")
            sql.execSQL("CREATE TABLE UnitList (ID INTEGER PRIMARY KEY, Name TEXT)")
            sql.execSQL("INSERT INTO UnitList VALUES (1, 'Jug')")
            sql.execSQL("CREATE TABLE MainItemList (ID INTEGER PRIMARY KEY, Name TEXT, Name_Eng TEXT, Name_Chi TEXT, Unit1 INTEGER, Price1 INTEGER, Discount INTEGER)")
            sql.execSQL("INSERT INTO MainItemList VALUES (501, 'သံပုရာရည်', 'Fresh Lime Jug', '鲜榨青柠汁', 1, 7000, 0)")
        }

        vm.importExternalDatabaseFileSync(tempDbFile)
        assertEquals(1, vm.uiState.value.catalog.size)
        assertEquals("90101", vm.uiState.value.catalog.first().code)
        assertTrue(vm.uiState.value.catalog.first().isDuet)
        assertEquals(1, vm.uiState.value.menuItems.size)
        assertEquals("Fresh Lime Jug", vm.uiState.value.menuItems.first().nameEn)

        tempDbFile.delete()
        dbManager.close()
    }
}
