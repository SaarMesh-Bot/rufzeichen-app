package de.hamlookup.rufzeichen.ui.tools

import android.net.Uri
import androidx.browser.customtabs.CustomTabsIntent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import de.hamlookup.rufzeichen.data.remote.DxSpot
import de.hamlookup.rufzeichen.ui.Loc
import de.hamlookup.rufzeichen.ui.ToolsViewModel
import kotlinx.coroutines.delay
import java.util.Locale

private val DX_BANDS = listOf("160M", "80M", "60M", "40M", "30M", "20M", "17M", "15M", "12M", "10M", "6M", "2M")
private val DX_MODES = listOf("CW", "SSB", "DIGI")
private val DX_CONTS = listOf("EU", "AF", "AS", "NA", "SA", "OC")

/** "2026-12-09T08:09:00Z" -> epoch ms (no java.time, minSdk 24). */
private fun isoToMs(iso: String): Long? = runCatching {
    val f = java.text.SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US)
    f.timeZone = java.util.TimeZone.getTimeZone("UTC")
    f.parse(iso)?.time
}.getOrNull()

private fun hhmm(iso: String): String =
    Regex("""T(\d{2}):(\d{2})""").find(iso)?.let { "${it.groupValues[1]}:${it.groupValues[2]}" } ?: iso

/** 14234.0 -> "14 234.0" */
private fun khz(v: Double): String {
    val s = "%.1f".format(Locale.US, v)
    val (int, dec) = s.split('.')
    val grouped = int.reversed().chunked(3).joinToString(" ").reversed()
    return "$grouped.$dec"
}

@Composable
fun DxClusterScreen(viewModel: ToolsViewModel, onOpenCallsign: (String) -> Unit) {
    val state by viewModel.dx.collectAsStateWithLifecycle()
    val context = LocalContext.current
    var now by remember { mutableLongStateOf(System.currentTimeMillis()) }

    // Refresh once a minute while the screen is visible.
    LaunchedEffect(Unit) {
        viewModel.loadDx()
        while (true) {
            delay(60_000L)
            now = System.currentTimeMillis()
            viewModel.loadDx(force = true)
        }
    }

    val f = state.filter
    Column(Modifier.fillMaxSize()) {
        ChipRow(listOf<String?>(null) + DX_BANDS, f.band, { it?.lowercase() ?: Loc.dxAllBands }) {
            viewModel.setDxFilter(f.copy(band = it))
        }
        ChipRow(listOf<String?>(null) + DX_MODES, f.mode, { Loc.dxMode(it) }) {
            viewModel.setDxFilter(f.copy(mode = it))
        }
        ChipRow(listOf<String?>(null) + DX_CONTS, f.continent, { Loc.dxCont(it) }) {
            viewModel.setDxFilter(f.copy(continent = it))
        }

        Row(Modifier.fillMaxWidth().padding(start = 16.dp, end = 4.dp), verticalAlignment = Alignment.CenterVertically) {
            val r = state.result
            Text(
                when {
                    r != null -> Loc.dxCount(r.spots.size, r.windowMinutes)
                    state.loading -> Loc.dxLoading
                    else -> ""
                },
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.weight(1f)
            )
            if (state.loading) {
                CircularProgressIndicator(Modifier.padding(12.dp).size(20.dp), strokeWidth = 2.dp)
            } else {
                IconButton(onClick = { now = System.currentTimeMillis(); viewModel.loadDx(force = true) }) {
                    Icon(Icons.Filled.Refresh, contentDescription = Loc.wxRefresh)
                }
            }
        }
        if (state.result?.stale == true || (state.error && state.result != null)) {
            Text(Loc.wxStale, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(horizontal = 16.dp))
        }

        val result = state.result
        when {
            result == null && state.error -> Column(
                Modifier.fillMaxSize().padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(Loc.dxError)
                Spacer(Modifier.height(12.dp))
                FilledTonalButton(onClick = { viewModel.loadDx(force = true) }) { Text(Loc.wxRetry) }
            }
            result == null -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            else -> LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(bottom = 16.dp)) {
                if (result.spots.isEmpty()) {
                    item {
                        Text(Loc.dxEmpty, Modifier.padding(16.dp), style = MaterialTheme.typography.bodyMedium)
                    }
                }
                items(result.spots, key = { "${it.dxcall}|${it.freqKhz}|${it.spotter}|${it.timeUtc}" }) { s ->
                    SpotRow(s, now) { onOpenCallsign(s.dxcall) }
                    HorizontalDivider()
                }
                item {
                    Column(Modifier.padding(16.dp)) {
                        Text(Loc.dxTapHint, style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Spacer(Modifier.height(6.dp))
                        Text(
                            Loc.dxSource(result.sourceName),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary,
                            textDecoration = TextDecoration.Underline,
                            modifier = Modifier.clickable {
                                runCatching {
                                    CustomTabsIntent.Builder().setShowTitle(true).build()
                                        .launchUrl(context, Uri.parse(result.sourceUrl))
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ChipRow(
    values: List<String?>,
    selected: String?,
    label: (String?) -> String,
    onSelect: (String?) -> Unit
) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        items(values) { v ->
            FilterChip(selected = selected == v, onClick = { onSelect(v) }, label = { Text(label(v)) })
        }
    }
}

@Composable
private fun SpotRow(s: DxSpot, nowMs: Long, onClick: () -> Unit) {
    val ageMin = isoToMs(s.timeUtc)?.let { ((nowMs - it) / 60_000L).coerceAtLeast(0) }
    Column(Modifier.fillMaxWidth().clickable(onClick = onClick).padding(horizontal = 16.dp, vertical = 10.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(s.dxcall, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace)
            Spacer(Modifier.width(8.dp))
            Text(
                listOfNotNull(s.country, s.continent).joinToString(" · "),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1, overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
            Text(
                "${hhmm(s.timeUtc)}z" + (ageMin?.let { " · " + Loc.dxAge(it) } ?: ""),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Spacer(Modifier.height(2.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(khz(s.freqKhz) + " kHz", style = MaterialTheme.typography.bodyMedium, fontFamily = FontFamily.Monospace)
            Spacer(Modifier.width(8.dp))
            s.mode?.let { Tag(Loc.dxMode(it)) }
            Spacer(Modifier.width(4.dp))
            s.band?.let { Tag(it.lowercase()) }
            if (s.lotw) { Spacer(Modifier.width(4.dp)); Tag("LoTW") }
        }
        val line = listOfNotNull(s.spotter?.let { "de $it" }, s.comment).joinToString(" · ")
        if (line.isNotBlank()) {
            Text(line, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2, overflow = TextOverflow.Ellipsis)
        }
    }
}

@Composable
private fun Tag(text: String) {
    Box(
        Modifier.background(MaterialTheme.colorScheme.secondaryContainer, RoundedCornerShape(6.dp))
            .padding(horizontal = 6.dp, vertical = 1.dp)
    ) {
        Text(text, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSecondaryContainer)
    }
}
