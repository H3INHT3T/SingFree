package org.openktv.room.ui

import android.provider.Settings
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.QueueMusic
import androidx.compose.material.icons.automirrored.rounded.ReceiptLong
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.LibraryMusic
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.MeetingRoom
import androidx.compose.material.icons.rounded.PersonSearch
import androidx.compose.material.icons.rounded.RestaurantMenu
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import org.openktv.room.data.LocalDatabaseManager
import org.openktv.room.model.ConnectionMode
import org.openktv.room.model.RoomDestination
import org.openktv.room.model.UiLanguage
import org.openktv.room.model.stringsFor
import org.openktv.room.ui.components.AudioMixerBottomSheet
import org.openktv.room.ui.components.CompactPhoneCueBar
import org.openktv.room.ui.components.ExpandedRoomCueBar
import org.openktv.room.ui.components.HandwritingSearchSheet
import org.openktv.room.ui.components.SongNumberKeypadSheet
import org.openktv.room.ui.components.VideoPreviewSheet
import org.openktv.room.ui.screens.ArtistsPane
import org.openktv.room.ui.screens.FoodMenuPane
import org.openktv.room.ui.screens.LightingControlPane
import org.openktv.room.ui.screens.OrderTrayAndInvoiceSidePane
import org.openktv.room.ui.screens.RoomAndMemberPane
import org.openktv.room.ui.screens.SongbookPane
import org.openktv.room.ui.screens.UpNextQueueSidePane
import org.openktv.room.ui.theme.OpenKtvTheme

private data class NavEntry(
    val destination: RoomDestination,
    val label: String,
    val icon: ImageVector,
    val badgeCount: Int = 0
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OpenKtvApp(
    roomViewModel: RoomViewModel = viewModel(),
    attachLocalSqlite: Boolean = true
) {
    val context = LocalContext.current
    val state by roomViewModel.uiState.collectAsState()
    val strings = remember(state.uiLanguage) { stringsFor(state.uiLanguage) }
    val snackbarHostState = remember { SnackbarHostState() }

    var showAudioMixerSheet by remember { mutableStateOf(false) }
    var showMobileQueueOrTraySheet by remember { mutableStateOf(false) }
    var showNumberKeypadSheet by remember { mutableStateOf(false) }
    var showHandwritingSheet by remember { mutableStateOf(false) }

    val reduceMotion = remember(context) {
        runCatching {
            Settings.Global.getFloat(
                context.contentResolver,
                Settings.Global.ANIMATOR_DURATION_SCALE,
                1f
            ) == 0f
        }.getOrDefault(false)
    }
    val navFadeDurationMs = if (reduceMotion) 0 else 180

    LaunchedEffect(attachLocalSqlite) {
        if (attachLocalSqlite) {
            runCatching {
                roomViewModel.attachDatabaseIfNeeded(LocalDatabaseManager(context.applicationContext))
            }
        }
    }

    val dbPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            roomViewModel.importExternalDatabaseUri(uri)
        }
    }

    LaunchedEffect(roomViewModel) {
        roomViewModel.snackbarEvents.collect { msg ->
            snackbarHostState.showSnackbar(message = msg)
        }
    }

    BackHandler(
        enabled = state.previewingSong != null ||
            state.selectedArtistFilter != null ||
            state.searchQuery.isNotEmpty() ||
            state.destination != RoomDestination.SONGS
    ) {
        when {
            state.previewingSong != null -> roomViewModel.closeVideoPreview()
            state.selectedArtistFilter != null -> roomViewModel.clearArtistFilter()
            state.searchQuery.isNotEmpty() -> roomViewModel.updateSearchQuery("")
            state.destination != RoomDestination.SONGS -> roomViewModel.setDestination(RoomDestination.SONGS)
        }
    }

    val screenWidthDp = LocalConfiguration.current.screenWidthDp
    // Material 3 Window Size Classes: Medium (600..839dp) & Expanded (>=840dp) use NavigationRail;
    // Expanded (>=840dp) also mounts the persistent 348dp right side pane & ExpandedRoomCueBar.
    val useNavigationRail = screenWidthDp >= 600
    val showPersistentSidePane = screenWidthDp >= 840

    val navEntries = listOf(
        NavEntry(RoomDestination.SONGS, strings.navSongs, Icons.Rounded.LibraryMusic, state.queue.size),
        NavEntry(RoomDestination.ARTISTS, strings.navArtists, Icons.Rounded.PersonSearch),
        NavEntry(RoomDestination.MENU, strings.navMenu, Icons.Rounded.RestaurantMenu, state.cart.sumOf { it.quantity }),
        NavEntry(RoomDestination.LIGHTING, strings.navLighting, Icons.Rounded.Lightbulb),
        NavEntry(RoomDestination.ROOM, strings.navRoom, Icons.Rounded.MeetingRoom)
    )

    val connectionBadge = when (state.serverConfig.mode) {
        ConnectionMode.CONNECTED -> "WS Live"
        ConnectionMode.CONNECTING -> "Syncing…"
        ConnectionMode.OFFLINE_DEMO -> "Demo"
        ConnectionMode.ERROR -> "Offline"
    }

    val onPickDbAction = {
        runCatching {
            dbPickerLauncher.launch(arrayOf("*/*"))
        }
        Unit
    }

    OpenKtvTheme(
        darkTheme = state.darkTheme,
        dynamicColor = state.dynamicColor
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            if (useNavigationRail) {
                Scaffold(
                    modifier = Modifier
                        .fillMaxSize()
                        .imePadding(),
                    contentWindowInsets = WindowInsets.safeDrawing,
                    snackbarHost = { SnackbarHost(snackbarHostState) },
                    containerColor = MaterialTheme.colorScheme.background,
                    topBar = {
                        if (!showPersistentSidePane) {
                            CompactRoomTopBar(
                                state = state,
                                strings = strings,
                                showRoomBadge = false,
                                onOpenQueueOrTray = { showMobileQueueOrTraySheet = true },
                                onCycleLanguage = {
                                    val nextLang = UiLanguage.entries[(state.uiLanguage.ordinal + 1) % UiLanguage.entries.size]
                                    roomViewModel.setUiLanguage(nextLang)
                                },
                                onToggleTheme = roomViewModel::toggleDarkTheme
                            )
                        }
                    }
                ) { innerPadding ->
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        NavigationRail(
                            modifier = Modifier.fillMaxHeight(),
                            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                            header = {
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = MaterialTheme.colorScheme.primaryContainer,
                                    modifier = Modifier.padding(top = 12.dp, bottom = 8.dp)
                                ) {
                                    Text(
                                        text = state.serverConfig.roomName,
                                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                    )
                                }
                            }
                        ) {
                            Spacer(Modifier.height(8.dp))
                            navEntries.forEach { entry ->
                                NavigationRailItem(
                                    selected = state.destination == entry.destination,
                                    onClick = { roomViewModel.setDestination(entry.destination) },
                                    icon = {
                                        NavBadgeIcon(entry)
                                    },
                                    label = { Text(entry.label, maxLines = 1, overflow = TextOverflow.Ellipsis) }
                                )
                                Spacer(Modifier.height(8.dp))
                            }

                            Spacer(Modifier.weight(1f))

                            IconButton(
                                onClick = { roomViewModel.toggleDarkTheme() },
                                modifier = Modifier
                                    .padding(bottom = 12.dp)
                                    .size(48.dp)
                            ) {
                                Icon(
                                    imageVector = if (state.darkTheme) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                                    contentDescription = "Toggle theme",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        VerticalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                        Column(modifier = Modifier.weight(1f)) {
                            Row(modifier = Modifier.weight(1f)) {
                                Box(modifier = Modifier.weight(1f)) {
                                    Crossfade(
                                        targetState = state.destination,
                                        animationSpec = tween(durationMillis = navFadeDurationMs),
                                        label = "destination_fade"
                                    ) { activeDestination ->
                                        PrimaryWorkspaceContent(
                                            destination = activeDestination,
                                            state = state,
                                            strings = strings,
                                            isExpandedTablet = showPersistentSidePane,
                                            viewModel = roomViewModel,
                                            onOpenNumberKeypad = { showNumberKeypadSheet = true },
                                            onOpenHandwritingPad = { showHandwritingSheet = true },
                                            onPickDbFile = onPickDbAction
                                        )
                                    }
                                }

                                if (showPersistentSidePane) {
                                    VerticalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                                    Surface(
                                        modifier = Modifier
                                            .width(348.dp)
                                            .fillMaxHeight(),
                                        color = MaterialTheme.colorScheme.surfaceContainerLow
                                    ) {
                                        if (state.destination == RoomDestination.MENU) {
                                            OrderTrayAndInvoiceSidePane(
                                                state = state,
                                                strings = strings,
                                                onUpdateCartQty = roomViewModel::updateCartQuantity,
                                                onClearCart = roomViewModel::clearCart,
                                                onSubmitOrder = roomViewModel::submitCartOrder,
                                                onRequestBill = roomViewModel::requestRoomBill
                                            )
                                        } else {
                                            UpNextQueueSidePane(
                                                activeTab = state.queuePaneTab,
                                                queue = state.queue,
                                                history = state.history,
                                                strings = strings,
                                                openInvoiceMmk = state.openInvoiceTotalMmk,
                                                connectionBadge = connectionBadge,
                                                onSelectTab = roomViewModel::setQueuePaneTab,
                                                onPromoteTrack = roomViewModel::promoteQueueItem,
                                                onRemoveTrack = roomViewModel::removeQueueItem,
                                                onClearQueue = roomViewModel::clearQueue,
                                                onQueueHistorySong = roomViewModel::queueSong,
                                                onOpenMenu = { roomViewModel.setDestination(RoomDestination.MENU) }
                                            )
                                        }
                                    }
                                }
                            }

                            if (showPersistentSidePane) {
                                ExpandedRoomCueBar(
                                    playback = state.playback,
                                    strings = strings,
                                    onToggleVocal = roomViewModel::toggleVocalMode,
                                    onPitchDelta = roomViewModel::adjustPitch,
                                    onResetPitch = roomViewModel::resetPitch,
                                    onOpenMixer = { showAudioMixerSheet = true },
                                    onToggleMute = roomViewModel::toggleMute,
                                    onTogglePlayPause = roomViewModel::togglePlayPause,
                                    onReplay = roomViewModel::replayCurrentSong,
                                    onSkipNext = roomViewModel::skipNext
                                )
                            } else {
                                CompactPhoneCueBar(
                                    playback = state.playback,
                                    strings = strings,
                                    onExpandControls = { showAudioMixerSheet = true },
                                    onToggleVocal = roomViewModel::toggleVocalMode,
                                    onTogglePlayPause = roomViewModel::togglePlayPause,
                                    onSkipNext = roomViewModel::skipNext
                                )
                            }
                        }
                    }
                }
            } else {
                Scaffold(
                    modifier = Modifier
                        .fillMaxSize()
                        .imePadding(),
                    contentWindowInsets = WindowInsets.safeDrawing,
                    snackbarHost = { SnackbarHost(snackbarHostState) },
                    containerColor = MaterialTheme.colorScheme.background,
                    topBar = {
                        CompactRoomTopBar(
                            state = state,
                            strings = strings,
                            showRoomBadge = true,
                            onOpenQueueOrTray = { showMobileQueueOrTraySheet = true },
                            onCycleLanguage = {
                                val nextLang = UiLanguage.entries[(state.uiLanguage.ordinal + 1) % UiLanguage.entries.size]
                                roomViewModel.setUiLanguage(nextLang)
                            },
                            onToggleTheme = roomViewModel::toggleDarkTheme
                        )
                    },
                    bottomBar = {
                        Column {
                            CompactPhoneCueBar(
                                playback = state.playback,
                                strings = strings,
                                onExpandControls = { showAudioMixerSheet = true },
                                onToggleVocal = roomViewModel::toggleVocalMode,
                                onTogglePlayPause = roomViewModel::togglePlayPause,
                                onSkipNext = roomViewModel::skipNext
                            )
                            NavigationBar(
                                containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                            ) {
                                navEntries.forEach { entry ->
                                    NavigationBarItem(
                                        selected = state.destination == entry.destination,
                                        onClick = { roomViewModel.setDestination(entry.destination) },
                                        icon = { NavBadgeIcon(entry) },
                                        label = {
                                            Text(
                                                text = entry.label,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                    )
                                }
                            }
                        }
                    }
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        Crossfade(
                            targetState = state.destination,
                            animationSpec = tween(durationMillis = navFadeDurationMs),
                            label = "phone_destination_fade"
                        ) { activeDestination ->
                            PrimaryWorkspaceContent(
                                destination = activeDestination,
                                state = state,
                                strings = strings,
                                isExpandedTablet = false,
                                viewModel = roomViewModel,
                                onOpenNumberKeypad = { showNumberKeypadSheet = true },
                                onOpenHandwritingPad = { showHandwritingSheet = true },
                                onPickDbFile = onPickDbAction
                            )
                        }
                    }
                }
            }

            if (showAudioMixerSheet) {
                AudioMixerBottomSheet(
                    playback = state.playback,
                    uiLanguage = state.uiLanguage,
                    onDismiss = { showAudioMixerSheet = false },
                    onSelectVocalChannel = roomViewModel::setVocalChannelMode,
                    onToggleMute = roomViewModel::toggleMute,
                    onPitchDelta = roomViewModel::adjustPitch,
                    onResetPitch = roomViewModel::resetPitch,
                    onMasterVolChange = roomViewModel::setMasterVolume,
                    onMicVolChange = roomViewModel::setMicVolume,
                    onEqSelect = roomViewModel::setEqPreset,
                    onEqBandChange = roomViewModel::setEqBandGain
                )
            }

            if (showNumberKeypadSheet) {
                SongNumberKeypadSheet(
                    catalog = state.catalog,
                    initialDigits = state.searchQuery,
                    onDismiss = { showNumberKeypadSheet = false },
                    onApplyCodeToSearch = roomViewModel::updateSearchQuery,
                    onQueueSong = roomViewModel::queueSong
                )
            }

            if (showHandwritingSheet) {
                HandwritingSearchSheet(
                    currentQuery = state.searchQuery,
                    catalog = state.catalog,
                    onDismiss = { showHandwritingSheet = false },
                    onAppendToken = roomViewModel::appendHandwritingToken,
                    onClearQuery = { roomViewModel.updateSearchQuery("") }
                )
            }

            state.previewingSong?.let { previewSong ->
                val previewStreamUrl = state.serverConfig.videoStreamBaseUrl
                    .takeIf { it.isNotBlank() }
                    ?.let { base -> "${base.trimEnd('/')}/${previewSong.code}.mp4" }

                VideoPreviewSheet(
                    song = previewSong,
                    connectionMode = state.serverConfig.mode,
                    streamPreviewUrl = previewStreamUrl,
                    onDismiss = roomViewModel::closeVideoPreview,
                    onQueueSong = roomViewModel::queueSong
                )
            }

            if (showMobileQueueOrTraySheet) {
                ModalBottomSheet(
                    onDismissRequest = { showMobileQueueOrTraySheet = false },
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                ) {
                    Box(modifier = Modifier.height(520.dp)) {
                        if (state.destination == RoomDestination.MENU) {
                            OrderTrayAndInvoiceSidePane(
                                state = state,
                                strings = strings,
                                onUpdateCartQty = roomViewModel::updateCartQuantity,
                                onClearCart = roomViewModel::clearCart,
                                onSubmitOrder = {
                                    roomViewModel.submitCartOrder()
                                    showMobileQueueOrTraySheet = false
                                },
                                onRequestBill = roomViewModel::requestRoomBill
                            )
                        } else {
                            UpNextQueueSidePane(
                                activeTab = state.queuePaneTab,
                                queue = state.queue,
                                history = state.history,
                                strings = strings,
                                openInvoiceMmk = state.openInvoiceTotalMmk,
                                connectionBadge = connectionBadge,
                                onSelectTab = roomViewModel::setQueuePaneTab,
                                onPromoteTrack = roomViewModel::promoteQueueItem,
                                onRemoveTrack = roomViewModel::removeQueueItem,
                                onClearQueue = roomViewModel::clearQueue,
                                onQueueHistorySong = roomViewModel::queueSong,
                                onOpenMenu = {
                                    showMobileQueueOrTraySheet = false
                                    roomViewModel.setDestination(RoomDestination.MENU)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun NavBadgeIcon(entry: NavEntry) {
    if (entry.badgeCount > 0) {
        BadgedBox(
            badge = {
                Badge { Text(entry.badgeCount.toString()) }
            }
        ) {
            Icon(entry.icon, contentDescription = entry.label)
        }
    } else {
        Icon(entry.icon, contentDescription = entry.label)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CompactRoomTopBar(
    state: RoomUiState,
    strings: org.openktv.room.model.AppStrings,
    showRoomBadge: Boolean,
    onOpenQueueOrTray: () -> Unit,
    onCycleLanguage: () -> Unit,
    onToggleTheme: () -> Unit
) {
    val isMenu = state.destination == RoomDestination.MENU
    val count = if (isMenu) state.cart.sumOf { it.quantity } else state.queue.size

    TopAppBar(
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                if (showRoomBadge) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Text(
                            text = state.serverConfig.roomName,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            maxLines = 1,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                        )
                    }
                }
                Text(
                    text = when (state.destination) {
                        RoomDestination.SONGS -> strings.songbookTitle
                        RoomDestination.ARTISTS -> strings.navArtists
                        RoomDestination.MENU -> strings.menuTitle
                        RoomDestination.LIGHTING -> strings.lightingTitle
                        RoomDestination.ROOM -> strings.roomSettingsTitle
                    },
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        },
        actions = {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(end = 8.dp)
            ) {
                FilledTonalButton(
                    onClick = onOpenQueueOrTray,
                    contentPadding = PaddingValues(horizontal = 10.dp),
                    modifier = Modifier
                        .widthIn(min = 48.dp)
                        .heightIn(min = 48.dp)
                ) {
                    Icon(
                        imageVector = if (isMenu) {
                            Icons.AutoMirrored.Rounded.ReceiptLong
                        } else {
                            Icons.AutoMirrored.Rounded.QueueMusic
                        },
                        contentDescription = if (isMenu) strings.trayTitle else strings.upNextTitle,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(count.toString())
                }
                IconButton(
                    onClick = onCycleLanguage,
                    modifier = Modifier.size(48.dp)
                ) {
                    Text(
                        text = state.uiLanguage.shortLabel,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                        maxLines = 1
                    )
                }
                IconButton(
                    onClick = onToggleTheme,
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(
                        imageVector = if (state.darkTheme) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                        contentDescription = "Toggle theme"
                    )
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.background
        )
    )
}

@Composable
private fun PrimaryWorkspaceContent(
    destination: RoomDestination,
    state: RoomUiState,
    strings: org.openktv.room.model.AppStrings,
    isExpandedTablet: Boolean,
    viewModel: RoomViewModel,
    onOpenNumberKeypad: () -> Unit,
    onOpenHandwritingPad: () -> Unit,
    onPickDbFile: () -> Unit
) {
    when (destination) {
        RoomDestination.SONGS -> SongbookPane(
            state = state,
            strings = strings,
            isExpandedTablet = isExpandedTablet,
            onSearchChange = viewModel::updateSearchQuery,
            onOpenNumberKeypad = onOpenNumberKeypad,
            onOpenHandwritingPad = onOpenHandwritingPad,
            onSelectLanguage = viewModel::selectSongLanguage,
            onSelectCategory = viewModel::selectSongCategory,
            onSelectWordCount = viewModel::selectWordCountFilter,
            onSelectInitialLetter = viewModel::selectInitialLetter,
            onToggleFavorites = viewModel::toggleFavoritesFilter,
            onClearArtist = viewModel::clearArtistFilter,
            onPreviewSong = viewModel::openVideoPreview,
            onQueueSong = viewModel::queueSong,
            onToggleFavoriteSong = viewModel::toggleFavoriteSong,
            onSelectUiLanguage = viewModel::setUiLanguage
        )
        RoomDestination.ARTISTS -> ArtistsPane(
            artists = state.artists,
            selectedCategory = state.selectedArtistCategory,
            isExpandedTablet = isExpandedTablet,
            onSelectCategory = viewModel::selectArtistCategory,
            onSelectArtist = viewModel::openArtistSongs
        )
        RoomDestination.MENU -> FoodMenuPane(
            state = state,
            strings = strings,
            isExpandedTablet = isExpandedTablet,
            onMenuSearchChange = viewModel::updateMenuSearchQuery,
            onSelectCategory = viewModel::selectMenuCategory,
            onAddItemTier = viewModel::addToCart
        )
        RoomDestination.LIGHTING -> LightingControlPane(
            state = state,
            strings = strings,
            isExpandedTablet = isExpandedTablet,
            onSelectPreset = viewModel::applyLightingPreset,
            onToggleZone = viewModel::toggleLightZone,
            onZoneBrightnessChange = viewModel::setZoneBrightness,
            onSelectRgb = viewModel::selectRgbSwatch
        )
        RoomDestination.ROOM -> RoomAndMemberPane(
            state = state,
            strings = strings,
            isExpandedTablet = isExpandedTablet,
            onSignInMember = viewModel::signInMember,
            onQueueAllFavorites = viewModel::queueAllMemberFavorites,
            onScanTabletDatabase = viewModel::scanTabletDatabaseFolder,
            onPickDatabaseFile = onPickDbFile,
            onUpdateServerFields = viewModel::updateServerEndpoint,
            onConnectServer = viewModel::connectToRoomServer,
            onUseOfflineDemo = viewModel::switchToOfflineDemo,
            onSelectLanguage = viewModel::setUiLanguage,
            onToggleTheme = viewModel::toggleDarkTheme,
            onToggleDynamicColor = viewModel::toggleDynamicColor
        )
    }
}
