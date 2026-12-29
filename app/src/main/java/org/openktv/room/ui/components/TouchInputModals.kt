package org.openktv.room.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Backspace
import androidx.compose.material.icons.automirrored.rounded.PlaylistAdd
import androidx.compose.material.icons.automirrored.rounded.Undo
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.VerticalAlignTop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import org.openktv.room.model.Song
import kotlin.math.abs
import kotlin.math.hypot

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SongNumberKeypadSheet(
    catalog: List<Song>,
    initialDigits: String,
    onDismiss: () -> Unit,
    onApplyCodeToSearch: (String) -> Unit,
    onQueueSong: (Song, Boolean) -> Unit
) {
    var codeDigits by remember { mutableStateOf(initialDigits.filter { it.isDigit() }.take(6)) }
    val exactMatch = remember(codeDigits, catalog) {
        if (codeDigits.isEmpty()) null
        else catalog.firstOrNull { it.code == codeDigits }
            ?: catalog.firstOrNull { it.code.startsWith(codeDigits) }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Direct Song Number Keypad",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                FilledTonalButton(
                    onClick = {
                        onApplyCodeToSearch(codeDigits)
                        onDismiss()
                    },
                    modifier = Modifier.heightIn(min = 48.dp)
                ) {
                    Text("Filter Catalog")
                }
            }

            Surface(
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surfaceContainer,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = if (codeDigits.isEmpty()) "# _ _ _ _ _" else "# $codeDigits",
                        style = MaterialTheme.typography.headlineMedium.copy(fontFamily = FontFamily.Monospace),
                        color = MaterialTheme.colorScheme.primary
                    )

                    if (exactMatch != null) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${exactMatch.code} · ${exactMatch.title}",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = exactMatch.artist,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                FilledTonalButton(
                                    onClick = {
                                        onQueueSong(exactMatch, false)
                                        onDismiss()
                                    },
                                    modifier = Modifier.heightIn(min = 48.dp)
                                ) {
                                    Icon(Icons.AutoMirrored.Rounded.PlaylistAdd, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text("Queue")
                                }
                                Button(
                                    onClick = {
                                        onQueueSong(exactMatch, true)
                                        onDismiss()
                                    },
                                    modifier = Modifier.heightIn(min = 48.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = MaterialTheme.colorScheme.tertiary,
                                        contentColor = MaterialTheme.colorScheme.onTertiary
                                    )
                                ) {
                                    Icon(Icons.Rounded.VerticalAlignTop, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text("Top")
                                }
                            }
                        }
                    } else {
                        Text(
                            text = if (codeDigits.isEmpty()) "Enter a 5-digit song code (e.g. 10482, 20914, 30519)"
                            else "No exact song code starts with $codeDigits",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            val rows = listOf(
                listOf("1", "2", "3"),
                listOf("4", "5", "6"),
                listOf("7", "8", "9"),
                listOf("CLR", "0", "DEL")
            )
            rows.forEach { rowKeys ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    rowKeys.forEach { key ->
                        FilledTonalButton(
                            onClick = {
                                when (key) {
                                    "CLR" -> codeDigits = ""
                                    "DEL" -> if (codeDigits.isNotEmpty()) codeDigits = codeDigits.dropLast(1)
                                    else -> if (codeDigits.length < 6) codeDigits += key
                                }
                            },
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 54.dp),
                            colors = ButtonDefaults.filledTonalButtonColors(
                                containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
                            )
                        ) {
                            if (key == "DEL") {
                                Icon(Icons.AutoMirrored.Rounded.Backspace, contentDescription = "Backspace")
                            } else {
                                Text(
                                    text = key,
                                    style = MaterialTheme.typography.titleMedium.copy(fontFamily = FontFamily.Monospace)
                                )
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(12.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HandwritingSearchSheet(
    currentQuery: String,
    catalog: List<Song>,
    onDismiss: () -> Unit,
    onAppendToken: (String) -> Unit,
    onClearQuery: () -> Unit
) {
    val completedStrokes = remember { mutableStateListOf<List<Offset>>() }
    val activeStroke = remember { mutableStateListOf<Offset>() }

    val candidates = remember(completedStrokes.size, currentQuery, catalog) {
        suggestFromStrokes(completedStrokes, currentQuery, catalog)
    }

    val strokeColor = MaterialTheme.colorScheme.primary

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Handwriting Pad",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = if (currentQuery.isEmpty()) "Draw letters or characters below, then tap a candidate"
                        else "Search query: \"$currentQuery\"",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilledTonalButton(
                        onClick = {
                            if (completedStrokes.isNotEmpty()) completedStrokes.removeAt(completedStrokes.lastIndex)
                        },
                        enabled = completedStrokes.isNotEmpty(),
                        modifier = Modifier.heightIn(min = 48.dp)
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.Undo, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Undo")
                    }
                    FilledTonalButton(
                        onClick = {
                            completedStrokes.clear()
                            activeStroke.clear()
                            onClearQuery()
                        },
                        modifier = Modifier.heightIn(min = 48.dp)
                    ) {
                        Icon(Icons.Rounded.Clear, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Clear")
                    }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                candidates.forEach { token ->
                    SuggestionChip(
                        onClick = {
                            onAppendToken(token)
                            completedStrokes.clear()
                        },
                        modifier = Modifier.heightIn(min = 48.dp),
                        label = {
                            Text(
                                text = token,
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                    )
                }
            }

            Surface(
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surfaceContainer,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    if (completedStrokes.isEmpty() && activeStroke.isEmpty()) {
                        Text(
                            text = "Write Myanmar (မ, ရ, ပ), English (A-Z), or Chinese (月, 星) strokes here",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }

                    Canvas(
                        modifier = Modifier
                            .fillMaxSize()
                            .pointerInput(Unit) {
                                detectDragGestures(
                                    onDragStart = { offset ->
                                        activeStroke.clear()
                                        activeStroke.add(offset)
                                    },
                                    onDrag = { change, _ ->
                                        change.consume()
                                        activeStroke.add(change.position)
                                    },
                                    onDragEnd = {
                                        if (activeStroke.size > 1) {
                                            completedStrokes.add(activeStroke.toList())
                                        }
                                        activeStroke.clear()
                                    },
                                    onDragCancel = {
                                        activeStroke.clear()
                                    }
                                )
                            }
                    ) {
                        val all = completedStrokes + listOf(activeStroke.toList())
                        all.forEach { pts ->
                            if (pts.size > 1) {
                                val path = Path().apply {
                                    moveTo(pts.first().x, pts.first().y)
                                    for (i in 1 until pts.size) {
                                        lineTo(pts[i].x, pts[i].y)
                                    }
                                }
                                drawPath(
                                    path = path,
                                    color = strokeColor,
                                    style = Stroke(
                                        width = 8f,
                                        cap = StrokeCap.Round,
                                        join = StrokeJoin.Round
                                    )
                                )
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(10.dp))
        }
    }
}

private fun suggestFromStrokes(
    strokes: List<List<Offset>>,
    currentQuery: String,
    catalog: List<Song>
): List<String> {
    if (strokes.isEmpty()) {
        val starters = listOf("မ", "ရ", "ည", "ပ", "တ", "သ", "M", "C", "G", "P", "月", "星", "港", "微")
        return if (currentQuery.isBlank()) starters else {
            val matchingWords = catalog
                .filter { it.title.contains(currentQuery, ignoreCase = true) || it.artist.contains(currentQuery, ignoreCase = true) }
                .map { it.title.split(" ").first() }
                .distinct()
                .take(6)
            (matchingWords + starters).distinct().take(10)
        }
    }

    val strokeCount = strokes.size
    val first = strokes.first()
    val dx = abs(first.last().x - first.first().x)
    val dy = abs(first.last().y - first.first().y)
    val endToStartDist = hypot(
        (first.last().x - first.first().x).toDouble(),
        (first.last().y - first.first().y).toDouble()
    )
    var pathLength = 0.0
    for (i in 1 until first.size) {
        pathLength += hypot(
            (first[i].x - first[i - 1].x).toDouble(),
            (first[i].y - first[i - 1].y).toDouble()
        )
    }
    val isClosedOrCurved = pathLength > endToStartDist * 1.65

    return when {
        strokeCount == 1 && isClosedOrCurved ->
            listOf("မ", "စ", "ပ", "ဂ", "ဝ", "O", "C", "G", "S", "Q")
        strokeCount == 1 && dy > dx * 1.4f ->
            listOf("I", "L", "1", "J", "ရ", "ာ", "T")
        strokeCount == 1 ->
            listOf("တ", "င", "A", "M", "N", "Z", "一")
        strokeCount == 2 ->
            listOf("ည", "က", "သ", "အ", "K", "T", "X", "P", "D", "月")
        else ->
            listOf("မန္တလေး", "ရွှေ", "ပိတောက်", "港", "星", "微", "M", "W", "E", "B")
    }
}
