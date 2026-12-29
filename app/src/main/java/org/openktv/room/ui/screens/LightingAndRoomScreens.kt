package org.openktv.room.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.PlaylistAdd
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.CloudOff
import androidx.compose.material.icons.rounded.FolderOpen
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Link
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Storage
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import org.openktv.room.model.AppStrings
import org.openktv.room.model.ConnectionMode
import org.openktv.room.model.LightingPreset
import org.openktv.room.model.UiLanguage
import org.openktv.room.ui.RoomUiState

@Composable
fun LightingControlPane(
    state: RoomUiState,
    strings: AppStrings,
    isExpandedTablet: Boolean,
    onSelectPreset: (LightingPreset) -> Unit,
    onToggleZone: (String) -> Unit,
    onZoneBrightnessChange: (String, Int) -> Unit,
    onSelectRgb: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            horizontal = if (isExpandedTablet) 28.dp else 16.dp,
            vertical = 18.dp
        ),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = strings.lightingTitle,
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = state.activeLightingPreset.labelEn,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = strings.roomScenesTitle,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    LightingPreset.entries.forEach { preset ->
                        val active = state.activeLightingPreset == preset
                        val label = when (state.uiLanguage) {
                            UiLanguage.ENGLISH -> preset.labelEn
                            UiLanguage.MYANMAR -> preset.labelMm
                            UiLanguage.CHINESE -> preset.labelZh
                        }
                        FilterChip(
                            selected = active,
                            onClick = { onSelectPreset(preset) },
                            modifier = Modifier.heightIn(min = 48.dp),
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Rounded.Lightbulb,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                            },
                            label = { Text(label, style = MaterialTheme.typography.labelLarge) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                                containerColor = MaterialTheme.colorScheme.surfaceContainer
                            )
                        )
                    }
                }
                Text(
                    text = state.activeLightingPreset.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = strings.ambientRgbTitle,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    state.rgbSwatches.forEach { swatch ->
                        val selected = state.selectedRgbId == swatch.id
                        Surface(
                            onClick = { onSelectRgb(swatch.id) },
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.surfaceContainer,
                            border = BorderStroke(
                                width = if (selected) 2.dp else 1.dp,
                                color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                            ),
                            modifier = Modifier.heightIn(min = 48.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(18.dp)
                                        .clip(CircleShape)
                                        .background(Color(swatch.colorHex))
                                )
                                Text(
                                    text = swatch.name,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                if (selected) {
                                    Icon(
                                        imageVector = Icons.Rounded.Check,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        items(state.lightZones, key = { it.id }) { zone ->
            Surface(
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surfaceContainer
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = zone.localizedName(state.uiLanguage),
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = if (zone.isEnabled) "${zone.brightnessPercent}% output · ${zone.outputKey}" else "Off · ${zone.outputKey}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Switch(
                            checked = zone.isEnabled,
                            onCheckedChange = { onToggleZone(zone.id) }
                        )
                    }

                    Slider(
                        value = if (zone.isEnabled) zone.brightnessPercent.toFloat() else 0f,
                        onValueChange = { onZoneBrightnessChange(zone.id, it.toInt()) },
                        valueRange = 0f..100f
                    )
                }
            }
        }
    }
}

@Composable
fun RoomAndMemberPane(
    state: RoomUiState,
    strings: AppStrings,
    isExpandedTablet: Boolean,
    onSignInMember: (String, String, String) -> Unit,
    onQueueAllFavorites: () -> Unit,
    onScanTabletDatabase: () -> Unit,
    onPickDatabaseFile: () -> Unit,
    onUpdateServerFields: (String, String, String) -> Unit,
    onConnectServer: () -> Unit,
    onUseOfflineDemo: () -> Unit,
    onSelectLanguage: (UiLanguage) -> Unit,
    onToggleTheme: () -> Unit,
    onToggleDynamicColor: () -> Unit,
    modifier: Modifier = Modifier
) {
    var memberCode by remember(state.memberSession.memberCode) { mutableStateOf(state.memberSession.memberCode) }
    var displayName by remember(state.memberSession.displayName) { mutableStateOf(state.memberSession.displayName) }
    var memberPin by remember { mutableStateOf("") }
    var roomName by remember(state.serverConfig.roomName) { mutableStateOf(state.serverConfig.roomName) }
    var wsUrl by remember(state.serverConfig.endpointUrl) { mutableStateOf(state.serverConfig.endpointUrl) }
    var streamUrl by remember(state.serverConfig.videoStreamBaseUrl) { mutableStateOf(state.serverConfig.videoStreamBaseUrl) }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            horizontal = if (isExpandedTablet) 28.dp else 16.dp,
            vertical = 18.dp
        ),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = strings.roomSettingsTitle,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        item {
            Surface(
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surfaceContainer
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = strings.appearanceTitle,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        UiLanguage.entries.forEach { lang ->
                            FilterChip(
                                selected = state.uiLanguage == lang,
                                onClick = { onSelectLanguage(lang) },
                                modifier = Modifier.heightIn(min = 48.dp),
                                label = { Text(lang.fullName) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                    containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
                                )
                            )
                        }

                        FilledTonalButton(
                            onClick = onToggleTheme,
                            modifier = Modifier.heightIn(min = 48.dp)
                        ) {
                            Text(if (state.darkTheme) strings.switchToLight else strings.switchToDark)
                        }

                        FilterChip(
                            selected = state.dynamicColor,
                            onClick = onToggleDynamicColor,
                            modifier = Modifier.heightIn(min = 48.dp),
                            label = { Text(strings.dynamicColorLabel) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
                            )
                        )
                    }
                }
            }
        }

        item {
            Surface(
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surfaceContainer
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Person,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "${strings.memberCardTitle} (${state.memberSession.favoriteSongIds.size} saved)",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    if (isExpandedTablet) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedTextField(
                                value = memberCode,
                                onValueChange = { memberCode = it },
                                label = { Text("Member ID") },
                                singleLine = true,
                                modifier = Modifier.weight(0.32f)
                            )
                            OutlinedTextField(
                                value = displayName,
                                onValueChange = { displayName = it },
                                label = { Text("Display Name") },
                                singleLine = true,
                                modifier = Modifier.weight(0.4f)
                            )
                            OutlinedTextField(
                                value = memberPin,
                                onValueChange = { memberPin = it },
                                label = { Text("PIN") },
                                singleLine = true,
                                visualTransformation = PasswordVisualTransformation(),
                                modifier = Modifier.weight(0.28f)
                            )
                        }
                    } else {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                OutlinedTextField(
                                    value = memberCode,
                                    onValueChange = { memberCode = it },
                                    label = { Text("Member ID") },
                                    singleLine = true,
                                    modifier = Modifier.weight(0.55f)
                                )
                                OutlinedTextField(
                                    value = memberPin,
                                    onValueChange = { memberPin = it },
                                    label = { Text("PIN") },
                                    singleLine = true,
                                    visualTransformation = PasswordVisualTransformation(),
                                    modifier = Modifier.weight(0.45f)
                                )
                            }
                            OutlinedTextField(
                                value = displayName,
                                onValueChange = { displayName = it },
                                label = { Text("Display Name") },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = { onSignInMember(memberCode, displayName, memberPin) },
                            modifier = Modifier.heightIn(min = 48.dp)
                        ) {
                            Text(strings.signInMember)
                        }

                        FilledTonalButton(
                            onClick = onQueueAllFavorites,
                            modifier = Modifier.heightIn(min = 48.dp)
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.PlaylistAdd, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(strings.queueAllFavorites)
                        }
                    }
                }
            }
        }

        item {
            Surface(
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surfaceContainer
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Storage,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Column {
                            Text(
                                text = strings.localDbCardTitle,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = state.databaseStatusNote,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = onPickDatabaseFile,
                            modifier = Modifier.heightIn(min = 48.dp)
                        ) {
                            Icon(Icons.Rounded.FolderOpen, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Import .db3 / .sqlite File")
                        }

                        FilledTonalButton(
                            onClick = onScanTabletDatabase,
                            modifier = Modifier.heightIn(min = 48.dp)
                        ) {
                            Text("Scan /MI7Droid/Database")
                        }
                    }
                }
            }
        }

        item {
            Surface(
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surfaceContainer
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = if (state.serverConfig.mode == ConnectionMode.CONNECTED) {
                                Icons.Rounded.CloudDone
                            } else {
                                Icons.Rounded.CloudOff
                            },
                            contentDescription = null,
                            tint = if (state.serverConfig.mode == ConnectionMode.CONNECTED) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            }
                        )
                        Column {
                            Text(
                                text = strings.serverCardTitle,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = state.serverConfig.statusDetail,
                                style = MaterialTheme.typography.bodySmall,
                                color = if (state.serverConfig.mode == ConnectionMode.ERROR) {
                                    MaterialTheme.colorScheme.error
                                } else {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                }
                            )
                        }
                    }

                    if (isExpandedTablet) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedTextField(
                                value = roomName,
                                onValueChange = {
                                    roomName = it
                                    onUpdateServerFields(it, wsUrl, streamUrl)
                                },
                                label = { Text("Room Code") },
                                singleLine = true,
                                modifier = Modifier.weight(0.3f)
                            )
                            OutlinedTextField(
                                value = wsUrl,
                                onValueChange = {
                                    wsUrl = it
                                    onUpdateServerFields(roomName, it, streamUrl)
                                },
                                label = { Text("WebSocket Endpoint") },
                                singleLine = true,
                                modifier = Modifier.weight(0.7f)
                            )
                        }
                    } else {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            OutlinedTextField(
                                value = roomName,
                                onValueChange = {
                                    roomName = it
                                    onUpdateServerFields(it, wsUrl, streamUrl)
                                },
                                label = { Text("Room Code") },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                            OutlinedTextField(
                                value = wsUrl,
                                onValueChange = {
                                    wsUrl = it
                                    onUpdateServerFields(roomName, it, streamUrl)
                                },
                                label = { Text("WebSocket Endpoint") },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }

                    OutlinedTextField(
                        value = streamUrl,
                        onValueChange = {
                            streamUrl = it
                            onUpdateServerFields(roomName, wsUrl, it)
                        },
                        label = { Text("Optional MV Preview Stream Base URL") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = {
                                onUpdateServerFields(roomName, wsUrl, streamUrl)
                                onConnectServer()
                            },
                            modifier = Modifier.heightIn(min = 48.dp)
                        ) {
                            Icon(Icons.Rounded.Link, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(strings.connectServer)
                        }

                        FilledTonalButton(
                            onClick = onUseOfflineDemo,
                            modifier = Modifier.heightIn(min = 48.dp)
                        ) {
                            Text(strings.offlineDemoMode)
                        }
                    }
                }
            }
        }
    }
}
