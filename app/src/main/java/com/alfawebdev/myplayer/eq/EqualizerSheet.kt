package com.alfawebdev.myplayer.eq

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EqualizerSheet(onDismiss: () -> Unit) {
    val context = LocalContext.current
    val settings by EqStore.settings.collectAsState()
    fun save(value: AudioEffectsSettings) = EqStore.set(context, value)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp)
                .padding(bottom = 32.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Equalizer", style = MaterialTheme.typography.titleLarge, modifier = Modifier.weight(1f))
                Switch(
                    checked = settings.equalizerEnabled,
                    onCheckedChange = { save(settings.copy(equalizerEnabled = it)) },
                )
            }
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()).padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                EqualizerPreset.ALL_PRESETS.forEach { preset ->
                    FilterChip(
                        selected = settings.equalizerEnabled && settings.bandLevelsDb == preset.bandLevels,
                        onClick = { save(settings.copy(equalizerEnabled = true, bandLevelsDb = preset.bandLevels)) },
                        label = { Text(preset.displayName.lowercase().replaceFirstChar { it.uppercase() }) },
                    )
                }
            }
            EqualizerPreset.BAND_FREQUENCIES.forEachIndexed { band, label ->
                val level = settings.bandLevelsDb[band]
                LabelledSlider(
                    label = label,
                    value = level.toFloat(),
                    range = -EqualizerDsp.MAX_BAND_DB.toFloat()..EqualizerDsp.MAX_BAND_DB.toFloat(),
                    shown = "${if (level > 0) "+" else ""}$level dB",
                    enabled = settings.equalizerEnabled,
                ) { new ->
                    save(
                        settings.copy(
                            bandLevelsDb = settings.bandLevelsDb.toMutableList().also { it[band] = new.roundToInt() },
                        ),
                    )
                }
            }
            Text("Effects", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(top = 16.dp))
            LabelledSlider("Bass", settings.bassBoostStrength.toFloat(), 0f..1000f, "${settings.bassBoostStrength / 10}%") {
                save(settings.copy(bassBoostStrength = it.roundToInt(), bassBoostEnabled = it > 0f))
            }
            LabelledSlider("Surround", settings.virtualizerStrength.toFloat(), 0f..1000f, "${settings.virtualizerStrength / 10}%") {
                save(settings.copy(virtualizerStrength = it.roundToInt(), virtualizerEnabled = it > 0f))
            }
            LabelledSlider("Loudness", settings.loudnessGainMb.toFloat(), 0f..1000f, "${settings.loudnessGainMb / 10}%") {
                save(settings.copy(loudnessGainMb = it.roundToInt(), loudnessEnabled = it > 0f))
            }
        }
    }
}

@Composable
private fun LabelledSlider(
    label: String,
    value: Float,
    range: ClosedFloatingPointRange<Float>,
    shown: String,
    enabled: Boolean = true,
    onChange: (Float) -> Unit,
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(label, style = MaterialTheme.typography.labelMedium, modifier = Modifier.width(64.dp))
        Slider(
            value = value,
            onValueChange = onChange,
            valueRange = range,
            enabled = enabled,
            modifier = Modifier.weight(1f),
        )
        Text(shown, style = MaterialTheme.typography.labelMedium, modifier = Modifier.width(56.dp).padding(start = 8.dp))
    }
}
