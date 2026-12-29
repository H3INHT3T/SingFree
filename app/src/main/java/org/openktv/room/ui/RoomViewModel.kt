package org.openktv.room.ui

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.openktv.room.data.DemoCatalog
import org.openktv.room.data.LocalDatabaseManager
import org.openktv.room.data.RoomWebSocketClient
import org.openktv.room.model.ArtistCategory
import org.openktv.room.model.ArtistSummary
import org.openktv.room.model.CartLine
import org.openktv.room.model.ConnectionMode
import org.openktv.room.model.EqPreset
import org.openktv.room.model.LightZone
import org.openktv.room.model.LightingPreset
import org.openktv.room.model.MemberSession
import org.openktv.room.model.MenuCategory
import org.openktv.room.model.MenuItem
import org.openktv.room.model.PlaybackState
import org.openktv.room.model.PlayedHistoryEntry
import org.openktv.room.model.QueuePaneTab
import org.openktv.room.model.QueuedTrack
import org.openktv.room.model.RgbSwatch
import org.openktv.room.model.RoomDestination
import org.openktv.room.model.ServerConfig
import org.openktv.room.model.Song
import org.openktv.room.model.SongCategory
import org.openktv.room.model.SongLanguage
import org.openktv.room.model.SubmittedOrder
import org.openktv.room.model.UiLanguage
import org.openktv.room.model.VocalChannelMode
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class RoomUiState(
    val darkTheme: Boolean = true,
    val dynamicColor: Boolean = false,
    val uiLanguage: UiLanguage = UiLanguage.ENGLISH,
    val destination: RoomDestination = RoomDestination.SONGS,
    val queuePaneTab: QueuePaneTab = QueuePaneTab.UP_NEXT,
    val searchQuery: String = "",
    val selectedWordCountFilter: Int? = null,
    val selectedInitialLetter: String? = null,
    val selectedSongLanguage: SongLanguage = SongLanguage.ALL,
    val selectedSongCategory: SongCategory = SongCategory.ALL,
    val selectedArtistCategory: ArtistCategory = ArtistCategory.ALL,
    val selectedArtistFilter: String? = null,
    val favoritesOnly: Boolean = false,
    val previewingSong: Song? = null,
    val catalog: List<Song> = DemoCatalog.songs,
    val queue: List<QueuedTrack> = DemoCatalog.initialQueue,
    val history: List<PlayedHistoryEntry> = DemoCatalog.initialHistory,
    val playback: PlaybackState = PlaybackState(currentSong = DemoCatalog.songs.first()),
    val menuSearchQuery: String = "",
    val selectedMenuCategory: MenuCategory = MenuCategory.ALL,
    val menuItems: List<MenuItem> = DemoCatalog.menuItems,
    val cart: List<CartLine> = emptyList(),
    val submittedOrders: List<SubmittedOrder> = DemoCatalog.initialOrders,
    val billRequested: Boolean = false,
    val activeLightingPreset: LightingPreset = LightingPreset.STUDIO_CUE,
    val lightZones: List<LightZone> = DemoCatalog.initialLightZones,
    val rgbSwatches: List<RgbSwatch> = DemoCatalog.rgbSwatches,
    val selectedRgbId: String = "jade",
    val memberSession: MemberSession = MemberSession(
        memberCode = "M-1042",
        displayName = "Room Guest",
        favoriteSongIds = setOf("s-10482", "s-20914")
    ),
    val serverConfig: ServerConfig = ServerConfig(),
    val databaseStatusNote: String = "Built-in multilingual demo catalog active (14 tracks, 6 F&B items)."
) {
    val availableInitials: List<String>
        get() = catalog
            .mapNotNull { it.abbreviation.firstOrNull()?.uppercase() }
            .distinct()
            .sorted()

    val filteredSongs: List<Song>
        get() {
            val q = searchQuery.trim().removePrefix("#").lowercase()
            return catalog.filter { song ->
                val matchesLang = selectedSongLanguage == SongLanguage.ALL || song.language == selectedSongLanguage
                val matchesCat = when (selectedSongCategory) {
                    SongCategory.ALL -> true
                    SongCategory.DUETS -> song.isDuet || song.category == SongCategory.DUETS
                    else -> song.category == selectedSongCategory
                }
                val matchesArtist = selectedArtistFilter == null ||
                    song.artist.contains(selectedArtistFilter, ignoreCase = true) ||
                    song.subtitle.contains(selectedArtistFilter, ignoreCase = true)
                val matchesFav = !favoritesOnly || memberSession.favoriteSongIds.contains(song.id)
                val matchesWordCount = when (selectedWordCountFilter) {
                    null -> true
                    4 -> song.wordCount >= 4
                    else -> song.wordCount == selectedWordCountFilter
                }
                val matchesInitial = selectedInitialLetter == null ||
                    song.abbreviation.startsWith(selectedInitialLetter, ignoreCase = true) ||
                    song.title.startsWith(selectedInitialLetter, ignoreCase = true)
                val matchesQuery = q.isEmpty() ||
                    song.code.lowercase().contains(q) ||
                    song.abbreviation.lowercase().startsWith(q) ||
                    song.title.lowercase().contains(q) ||
                    song.artist.lowercase().contains(q) ||
                    song.subtitle.lowercase().contains(q)
                matchesLang && matchesCat && matchesArtist && matchesFav &&
                    matchesWordCount && matchesInitial && matchesQuery
            }.sortedByDescending { it.popularityScore }
        }

    val artists: List<ArtistSummary>
        get() {
            if (selectedArtistCategory == ArtistCategory.ALBUMS) {
                return catalog
                    .groupBy { it.subtitle }
                    .map { (albumTitle, tracks) ->
                        ArtistSummary(
                            name = albumTitle,
                            language = tracks.first().language,
                            category = ArtistCategory.ALBUMS,
                            songCount = tracks.size,
                            sampleTrackTitle = tracks.first().title
                        )
                    }
                    .sortedByDescending { it.songCount }
            }
            return catalog
                .filter {
                    selectedArtistCategory == ArtistCategory.ALL || it.artistCategory == selectedArtistCategory
                }
                .groupBy { it.artist }
                .map { (artistName, tracks) ->
                    ArtistSummary(
                        name = artistName,
                        language = tracks.first().language,
                        category = tracks.first().artistCategory,
                        songCount = tracks.size,
                        sampleTrackTitle = tracks.first().title
                    )
                }
                .sortedByDescending { it.songCount }
        }

    val filteredMenu: List<MenuItem>
        get() {
            val mq = menuSearchQuery.trim().lowercase()
            return menuItems.filter { item ->
                val catOk = when (selectedMenuCategory) {
                    MenuCategory.ALL -> true
                    MenuCategory.SPECIALS -> item.isTodaySpecial
                    else -> item.category == selectedMenuCategory
                }
                val queryOk = mq.isEmpty() ||
                    item.nameEn.lowercase().contains(mq) ||
                    item.nameMm.lowercase().contains(mq) ||
                    item.nameZh.lowercase().contains(mq) ||
                    item.code.lowercase().contains(mq) ||
                    item.descriptionEn.lowercase().contains(mq)
                catOk && queryOk
            }
        }

    val cartSubtotalMmk: Int
        get() = cart.sumOf { it.lineTotalMmk }

    val openInvoiceTotalMmk: Int
        get() = submittedOrders.sumOf { it.totalMmk }
}

class RoomViewModel(
    enableRealtimeTicker: Boolean = true,
    private var localDb: LocalDatabaseManager? = null
) : ViewModel() {

    private val _uiState = MutableStateFlow(RoomUiState())
    val uiState: StateFlow<RoomUiState> = _uiState.asStateFlow()

    private val _snackbarEvents = MutableSharedFlow<String>(extraBufferCapacity = 6)
    val snackbarEvents: SharedFlow<String> = _snackbarEvents.asSharedFlow()

    private var nextQueueId = 100L
    private var tickerJob: Job? = null

    private val wsClient = RoomWebSocketClient(
        onConnected = {
            _uiState.update {
                it.copy(
                    serverConfig = it.serverConfig.copy(
                        mode = ConnectionMode.CONNECTED,
                        statusDetail = "Connected to MI5/MI7 room server (${it.serverConfig.endpointUrl})"
                    )
                )
            }
            emitNotice("Connected to room server")
        },
        onMessageJson = { _ -> },
        onDisconnected = { reason ->
            _uiState.update {
                it.copy(
                    serverConfig = it.serverConfig.copy(
                        mode = ConnectionMode.ERROR,
                        statusDetail = reason
                    )
                )
            }
        }
    )

    init {
        if (enableRealtimeTicker) {
            startPlaybackTicker()
        }
    }

    fun attachDatabaseIfNeeded(dbManager: LocalDatabaseManager) {
        if (localDb != null) return
        localDb = dbManager
        viewModelScope.launch(Dispatchers.IO) {
            val savedRoom = dbManager.loadPref("room_name")
            val savedUrl = dbManager.loadPref("ws_url")
            val savedMember = dbManager.loadPref("member_code") ?: "M-1042"
            val savedName = dbManager.loadPref("member_name") ?: "Room Guest"
            val savedFavs = dbManager.loadFavorites(savedMember)
            val playCounts = dbManager.loadPlayCounts()

            _uiState.update { state ->
                val mergedHistory = if (playCounts.isNotEmpty()) {
                    playCounts.mapNotNull { (songId, count) ->
                        state.catalog.find { it.id == songId }?.let { PlayedHistoryEntry(it, count) }
                    }
                } else state.history

                state.copy(
                    history = mergedHistory.ifEmpty { state.history },
                    memberSession = state.memberSession.copy(
                        memberCode = savedMember,
                        displayName = savedName,
                        favoriteSongIds = savedFavs ?: state.memberSession.favoriteSongIds
                    ),
                    serverConfig = state.serverConfig.copy(
                        roomName = savedRoom ?: state.serverConfig.roomName,
                        endpointUrl = savedUrl ?: state.serverConfig.endpointUrl
                    )
                )
            }
        }
    }

    private fun startPlaybackTicker() {
        tickerJob?.cancel()
        tickerJob = viewModelScope.launch {
            while (true) {
                delay(1000L)
                val current = _uiState.value.playback
                if (current.isPlaying) {
                    if (current.elapsedSec + 1 >= current.currentSong.durationSec) {
                        skipNext()
                    } else {
                        _uiState.update {
                            it.copy(playback = it.playback.copy(elapsedSec = it.playback.elapsedSec + 1))
                        }
                    }
                }
            }
        }
    }

    fun setDestination(destination: RoomDestination) {
        _uiState.update {
            it.copy(
                destination = destination,
                selectedArtistFilter = if (destination != RoomDestination.SONGS) null else it.selectedArtistFilter
            )
        }
    }

    fun setQueuePaneTab(tab: QueuePaneTab) {
        _uiState.update { it.copy(queuePaneTab = tab) }
    }

    fun toggleDarkTheme() {
        _uiState.update { it.copy(darkTheme = !it.darkTheme) }
    }

    fun toggleDynamicColor() {
        _uiState.update { it.copy(dynamicColor = !it.dynamicColor) }
    }

    fun setUiLanguage(language: UiLanguage) {
        _uiState.update { it.copy(uiLanguage = language) }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun appendHandwritingToken(token: String) {
        _uiState.update { state ->
            val next = if (state.searchQuery.isBlank()) token else state.searchQuery + token
            state.copy(searchQuery = next)
        }
    }

    fun selectWordCountFilter(wordCount: Int?) {
        _uiState.update {
            it.copy(selectedWordCountFilter = if (wordCount == null || it.selectedWordCountFilter == wordCount) null else wordCount)
        }
    }

    fun selectInitialLetter(letter: String?) {
        _uiState.update {
            it.copy(selectedInitialLetter = if (letter == null || it.selectedInitialLetter == letter) null else letter)
        }
    }

    fun selectSongLanguage(language: SongLanguage) {
        _uiState.update { it.copy(selectedSongLanguage = language) }
    }

    fun selectSongCategory(category: SongCategory) {
        _uiState.update { it.copy(selectedSongCategory = category, favoritesOnly = false) }
    }

    fun selectArtistCategory(category: ArtistCategory) {
        _uiState.update { it.copy(selectedArtistCategory = category) }
    }

    fun toggleFavoritesFilter() {
        _uiState.update { it.copy(favoritesOnly = !it.favoritesOnly) }
    }

    fun openArtistSongs(artistOrAlbumName: String) {
        _uiState.update {
            it.copy(
                destination = RoomDestination.SONGS,
                selectedArtistFilter = artistOrAlbumName,
                selectedSongLanguage = SongLanguage.ALL,
                selectedSongCategory = SongCategory.ALL
            )
        }
    }

    fun clearArtistFilter() {
        _uiState.update { it.copy(selectedArtistFilter = null) }
    }

    fun openVideoPreview(song: Song) {
        _uiState.update { it.copy(previewingSong = song) }
        wsClient.sendAction(
            action = "request_video_preview",
            legacyCmd = "-CTRL",
            payload = mapOf("SongID" to song.code, "SongTitle" to song.title)
        )
    }

    fun closeVideoPreview() {
        val prev = _uiState.value.previewingSong
        _uiState.update { it.copy(previewingSong = null) }
        if (prev != null) {
            wsClient.sendAction(
                action = "release_video_preview",
                legacyCmd = "-CTRL",
                payload = mapOf("SongID" to prev.code)
            )
        }
    }

    fun queueSong(song: Song, priorityTop: Boolean) {
        val entry = QueuedTrack(
            queueId = nextQueueId++,
            song = song,
            isPriority = priorityTop,
            requestedBy = _uiState.value.memberSession.displayName
        )
        _uiState.update { state ->
            val updated = if (priorityTop) {
                listOf(entry) + state.queue
            } else {
                state.queue + entry
            }
            state.copy(queue = updated, queuePaneTab = QueuePaneTab.UP_NEXT)
        }
        wsClient.sendAction(
            action = "queue_song",
            legacyCmd = "-CTRL",
            payload = mapOf(
                "SongID" to song.code,
                "SongTitle" to song.title,
                "ArtistName" to song.artist,
                "priority" to priorityTop.toString()
            )
        )
        emitNotice(
            if (priorityTop) "Pinned #${song.code} to top of queue"
            else "Added #${song.code} to queue"
        )
    }

    fun queueAllMemberFavorites() {
        val state = _uiState.value
        val favSongs = state.catalog.filter { state.memberSession.favoriteSongIds.contains(it.id) }
        if (favSongs.isEmpty()) {
            emitNotice("No saved member favorites yet — tap the heart icon on any song.")
            return
        }
        val entries = favSongs.map { song ->
            QueuedTrack(
                queueId = nextQueueId++,
                song = song,
                isPriority = false,
                requestedBy = state.memberSession.displayName
            )
        }
        _uiState.update { it.copy(queue = it.queue + entries, queuePaneTab = QueuePaneTab.UP_NEXT) }
        emitNotice("Added ${entries.size} member favorites to Up Next")
    }

    fun promoteQueueItem(queueId: Long) {
        _uiState.update { state ->
            val target = state.queue.find { it.queueId == queueId } ?: return@update state
            val rest = state.queue.filterNot { it.queueId == queueId }
            state.copy(queue = listOf(target.copy(isPriority = true)) + rest)
        }
        emitNotice("Moved song to top of Up Next")
    }

    fun removeQueueItem(queueId: Long) {
        _uiState.update { state ->
            state.copy(queue = state.queue.filterNot { it.queueId == queueId })
        }
    }

    fun clearQueue() {
        _uiState.update { it.copy(queue = emptyList()) }
        wsClient.sendAction("clear_playlist", mapOf("cmd" to "CLEAR PLAYLIST"), legacyCmd = "-CTRL")
        emitNotice("Cleared upcoming playlist")
    }

    fun toggleFavoriteSong(songId: String) {
        var updatedSet: Set<String> = emptySet()
        var memberId = ""
        _uiState.update { state ->
            val currentFavs = state.memberSession.favoriteSongIds
            updatedSet = if (currentFavs.contains(songId)) currentFavs - songId else currentFavs + songId
            memberId = state.memberSession.memberCode
            state.copy(memberSession = state.memberSession.copy(favoriteSongIds = updatedSet))
        }
        viewModelScope.launch(Dispatchers.IO) {
            localDb?.saveFavorites(memberId, updatedSet)
        }
    }

    fun togglePlayPause() {
        _uiState.update {
            val next = !it.playback.isPlaying
            wsClient.sendAction("player_control", mapOf("state" to if (next) "play" else "pause"))
            it.copy(playback = it.playback.copy(isPlaying = next))
        }
    }

    fun toggleMute() {
        _uiState.update {
            val nextMute = !it.playback.isMuted
            wsClient.sendAction("player_control", mapOf("mute" to nextMute.toString()))
            it.copy(playback = it.playback.copy(isMuted = nextMute))
        }
    }

    fun replayCurrentSong() {
        _uiState.update {
            wsClient.sendAction("player_control", mapOf("state" to "replay"))
            it.copy(playback = it.playback.copy(elapsedSec = 0, isPlaying = true))
        }
        emitNotice("Restarted current track")
    }

    fun skipNext() {
        val finishedSong = _uiState.value.playback.currentSong
        viewModelScope.launch(Dispatchers.IO) {
            localDb?.recordSongPlay(finishedSong)
        }
        _uiState.update { state ->
            val existingHistIdx = state.history.indexOfFirst { it.song.id == finishedSong.id }
            val updatedHistory = if (existingHistIdx >= 0) {
                state.history.mapIndexed { idx, h ->
                    if (idx == existingHistIdx) h.copy(playCount = h.playCount + 1) else h
                }.sortedByDescending { it.playCount }
            } else {
                listOf(PlayedHistoryEntry(finishedSong, 1)) + state.history
            }

            val nextQueued = state.queue.firstOrNull()
            if (nextQueued != null) {
                wsClient.sendAction("player_control", mapOf("state" to "skip", "SongID" to nextQueued.song.code))
                state.copy(
                    playback = state.playback.copy(
                        currentSong = nextQueued.song,
                        elapsedSec = 0,
                        isPlaying = true
                    ),
                    queue = state.queue.drop(1),
                    history = updatedHistory
                )
            } else {
                state.copy(
                    playback = state.playback.copy(elapsedSec = 0, isPlaying = false),
                    history = updatedHistory
                )
            }
        }
    }

    fun toggleVocalMode() {
        _uiState.update {
            val nextChannel = if (it.playback.vocalChannel == VocalChannelMode.INSTRUMENTAL) {
                VocalChannelMode.ORIGINAL
            } else {
                VocalChannelMode.INSTRUMENTAL
            }
            wsClient.sendAction("vocal_mode", mapOf("channel" to nextChannel.name))
            it.copy(playback = it.playback.copy(vocalChannel = nextChannel))
        }
    }

    fun setVocalChannelMode(mode: VocalChannelMode) {
        _uiState.update { it.copy(playback = it.playback.copy(vocalChannel = mode)) }
        wsClient.sendAction("vocal_mode", mapOf("channel" to mode.name))
    }

    fun adjustPitch(delta: Int) {
        _uiState.update {
            val clamped = (it.playback.pitchSemitones + delta).coerceIn(-6, 6)
            wsClient.sendAction("pitch_shift", mapOf("semitones" to clamped.toString()))
            it.copy(playback = it.playback.copy(pitchSemitones = clamped))
        }
    }

    fun resetPitch() {
        _uiState.update {
            wsClient.sendAction("pitch_shift", mapOf("semitones" to "0"))
            it.copy(playback = it.playback.copy(pitchSemitones = 0))
        }
    }

    fun setMasterVolume(volume: Int) {
        val clamped = volume.coerceIn(0, 100)
        _uiState.update {
            it.copy(playback = it.playback.copy(masterVolume = clamped, isMuted = clamped == 0))
        }
        wsClient.sendAction("volume", mapOf("master" to clamped.toString()))
    }

    fun setMicVolume(volume: Int) {
        val clamped = volume.coerceIn(0, 100)
        _uiState.update { it.copy(playback = it.playback.copy(micVolume = clamped)) }
        wsClient.sendAction("volume", mapOf("mic" to clamped.toString()))
    }

    fun setEqPreset(preset: EqPreset) {
        _uiState.update {
            it.copy(
                playback = it.playback.copy(
                    eqPreset = preset,
                    eqBandsDb = preset.bandGainsDb
                )
            )
        }
        wsClient.sendAction("eq_preset", mapOf("preset" to preset.name))
    }

    fun setEqBandGain(bandIndex: Int, gainDb: Int) {
        val clamped = gainDb.coerceIn(-12, 12)
        _uiState.update { state ->
            val updatedBands = state.playback.eqBandsDb.mapIndexed { idx, old ->
                if (idx == bandIndex) clamped else old
            }
            state.copy(playback = state.playback.copy(eqBandsDb = updatedBands))
        }
        wsClient.sendAction(
            "eq_band",
            mapOf("band" to bandIndex.toString(), "gainDb" to clamped.toString())
        )
    }

    fun updateMenuSearchQuery(query: String) {
        _uiState.update { it.copy(menuSearchQuery = query) }
    }

    fun selectMenuCategory(category: MenuCategory) {
        _uiState.update { it.copy(selectedMenuCategory = category) }
    }

    fun addToCart(item: MenuItem, tierIndex: Int) {
        _uiState.update { state ->
            val existingIndex = state.cart.indexOfFirst { it.item.id == item.id && it.tierIndex == tierIndex }
            val updated = if (existingIndex >= 0) {
                state.cart.mapIndexed { idx, line ->
                    if (idx == existingIndex) line.copy(quantity = line.quantity + 1) else line
                }
            } else {
                state.cart + CartLine(item = item, tierIndex = tierIndex, quantity = 1)
            }
            state.copy(cart = updated)
        }
    }

    fun updateCartQuantity(itemId: String, tierIndex: Int, delta: Int) {
        _uiState.update { state ->
            val updated = state.cart.mapNotNull { line ->
                if (line.item.id == itemId && line.tierIndex == tierIndex) {
                    val nextQty = line.quantity + delta
                    if (nextQty <= 0) null else line.copy(quantity = nextQty)
                } else {
                    line
                }
            }
            state.copy(cart = updated)
        }
    }

    fun clearCart() {
        _uiState.update { it.copy(cart = emptyList()) }
    }

    fun submitCartOrder() {
        val currentCart = _uiState.value.cart
        if (currentCart.isEmpty()) return
        val timeStamp = SimpleDateFormat("HH:mm", Locale.US).format(Date())
        val orderNum = "ORD-07${_uiState.value.submittedOrders.size + 1}"
        val newOrder = SubmittedOrder(
            id = orderNum,
            placedAt = timeStamp,
            lines = currentCart,
            statusLabel = "Preparing"
        )
        _uiState.update {
            it.copy(
                cart = emptyList(),
                submittedOrders = listOf(newOrder) + it.submittedOrders
            )
        }
        wsClient.sendAction(
            action = "-SendOrder",
            legacyCmd = "-EASYCASHIER",
            payload = mapOf(
                "orderId" to orderNum,
                "_DATA_Total" to newOrder.totalMmk.toString(),
                "Quantity" to currentCart.sumOf { it.quantity }.toString()
            )
        )
        emitNotice("Order $orderNum sent to EasyCashier counter")
    }

    fun requestRoomBill() {
        _uiState.update { it.copy(billRequested = true) }
        wsClient.sendAction(
            action = "-RequestBill",
            legacyCmd = "-EASYCASHIER",
            payload = mapOf(
                "room" to _uiState.value.serverConfig.roomName,
                "_DATA_Total" to _uiState.value.openInvoiceTotalMmk.toString()
            )
        )
        emitNotice("Bill requested for ${_uiState.value.serverConfig.roomName}")
    }

    fun applyLightingPreset(preset: LightingPreset) {
        _uiState.update { state ->
            // Order: Spot (Output_4), White (Output_5), Disco (Output_3), Laser (Output_2), Flash (Output_1)
            val levels = when (preset) {
                LightingPreset.STUDIO_CUE -> listOf(45, 35, 0, 0, 0)
                LightingPreset.WARM_LOUNGE -> listOf(40, 45, 0, 0, 0)
                LightingPreset.ACOUSTIC_SET -> listOf(70, 20, 25, 0, 0)
                LightingPreset.PARTY_PULSE -> listOf(55, 0, 85, 75, 65)
                LightingPreset.SERVICE_BRIGHT -> listOf(85, 90, 0, 0, 0)
            }
            val updatedZones = state.lightZones.mapIndexed { idx, z ->
                val lvl = levels.getOrElse(idx) { 0 }
                z.copy(isEnabled = lvl > 0, brightnessPercent = lvl)
            }
            state.copy(activeLightingPreset = preset, lightZones = updatedZones)
        }
        wsClient.sendAction(
            action = "lighting_preset",
            legacyCmd = "-LIGHTCTRL",
            payload = mapOf("preset" to preset.name)
        )
    }

    fun toggleLightZone(zoneId: String) {
        var changedZone: LightZone? = null
        _uiState.update { state ->
            val updated = state.lightZones.map { z ->
                if (z.id == zoneId) {
                    val nextOn = !z.isEnabled
                    val nextZone = z.copy(
                        isEnabled = nextOn,
                        brightnessPercent = if (nextOn && z.brightnessPercent == 0) 60 else z.brightnessPercent
                    )
                    changedZone = nextZone
                    nextZone
                } else z
            }
            state.copy(lightZones = updated)
        }
        changedZone?.let { z ->
            wsClient.sendAction(
                action = "-SWITCH",
                legacyCmd = "-LIGHTCTRL",
                payload = mapOf("Switch" to z.outputKey, "Value" to z.isEnabled.toString())
            )
        }
    }

    fun setZoneBrightness(zoneId: String, percent: Int) {
        val clamped = percent.coerceIn(0, 100)
        _uiState.update { state ->
            val updated = state.lightZones.map { z ->
                if (z.id == zoneId) z.copy(isEnabled = clamped > 0, brightnessPercent = clamped) else z
            }
            state.copy(lightZones = updated)
        }
    }

    fun selectRgbSwatch(swatchId: String) {
        _uiState.update { it.copy(selectedRgbId = swatchId) }
        wsClient.sendAction(
            action = "-RGB",
            legacyCmd = "-LIGHTCTRL",
            payload = mapOf("Value" to swatchId)
        )
    }

    fun signInMember(memberCode: String, displayName: String, passwordPin: String = "") {
        if (displayName.isBlank() && memberCode.isBlank()) return
        val cleanCode = memberCode.ifBlank { "M-1042" }.trim()
        val cleanName = displayName.ifBlank { "Member $cleanCode" }.trim()
        viewModelScope.launch(Dispatchers.IO) {
            localDb?.savePref("member_code", cleanCode)
            localDb?.savePref("member_name", cleanName)
            val storedFavs = localDb?.loadFavorites(cleanCode)
            _uiState.update {
                it.copy(
                    memberSession = it.memberSession.copy(
                        memberCode = cleanCode,
                        displayName = cleanName,
                        isSignedIn = true,
                        favoriteSongIds = storedFavs ?: it.memberSession.favoriteSongIds
                    )
                )
            }
            wsClient.sendAction(
                action = "member_login",
                legacyCmd = "-CTRL",
                payload = mapOf("memberCode" to cleanCode, "hasPin" to passwordPin.isNotEmpty().toString())
            )
            emitNotice("Signed in as $cleanName ($cleanCode)")
        }
    }

    fun importExternalDatabaseUri(uri: Uri) {
        val db = localDb ?: return
        viewModelScope.launch {
            val result = withContext(Dispatchers.IO) { db.importFromUri(uri) }
            applyDatabaseImport(result.songs, result.menuItems, result.summaryMessage)
        }
    }

    fun importExternalDatabaseFileSync(dbFile: File) {
        val db = localDb ?: return
        val result = db.importFromFile(dbFile)
        applyDatabaseImport(result.songs, result.menuItems, result.summaryMessage)
    }

    fun scanTabletDatabaseFolder() {
        val db = localDb
        if (db == null) {
            emitNotice("Storage scanner available on Android tablet hardware")
            return
        }
        viewModelScope.launch {
            val result = withContext(Dispatchers.IO) { db.scanStandardTabletFolder() }
            applyDatabaseImport(result.songs, result.menuItems, result.summaryMessage)
        }
    }

    private fun applyDatabaseImport(songs: List<Song>, menus: List<MenuItem>, message: String) {
        _uiState.update { state ->
            state.copy(
                catalog = if (songs.isNotEmpty()) songs else state.catalog,
                menuItems = if (menus.isNotEmpty()) menus else state.menuItems,
                databaseStatusNote = message
            )
        }
        emitNotice(message)
    }

    fun updateServerEndpoint(roomName: String, endpointUrl: String, videoStreamUrl: String = "") {
        val cleanRoom = roomName.ifBlank { "R-07" }.trim()
        val cleanUrl = endpointUrl.trim()
        _uiState.update {
            it.copy(
                serverConfig = it.serverConfig.copy(
                    roomName = cleanRoom,
                    endpointUrl = cleanUrl,
                    videoStreamBaseUrl = videoStreamUrl.trim()
                )
            )
        }
        viewModelScope.launch(Dispatchers.IO) {
            localDb?.savePref("room_name", cleanRoom)
            localDb?.savePref("ws_url", cleanUrl)
        }
    }

    fun connectToRoomServer() {
        val cfg = _uiState.value.serverConfig
        _uiState.update {
            it.copy(
                serverConfig = cfg.copy(
                    mode = ConnectionMode.CONNECTING,
                    statusDetail = "Connecting to ${cfg.endpointUrl}…"
                )
            )
        }
        wsClient.connect(cfg.endpointUrl, cfg.roomName)
    }

    fun switchToOfflineDemo() {
        wsClient.disconnect()
        _uiState.update {
            it.copy(
                serverConfig = it.serverConfig.copy(
                    mode = ConnectionMode.OFFLINE_DEMO,
                    statusDetail = "Offline demo catalog active (local SQLite persistence enabled)"
                )
            )
        }
        emitNotice("Switched to offline demo mode")
    }

    private fun emitNotice(message: String) {
        _snackbarEvents.tryEmit(message)
    }

    override fun onCleared() {
        wsClient.disconnect()
        super.onCleared()
    }
}
