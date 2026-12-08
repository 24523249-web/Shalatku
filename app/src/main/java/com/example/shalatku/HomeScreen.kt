package com.example.shalatku

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    prayers: List<Prayer>,
    selectedDay: Int = 0,
    onSelectDay: (Int) -> Unit = {},
    onSelectToday: () -> Unit = {},
    prayerTimes: PrayerTimesUiState,
    onRefreshPrayerTimes: () -> Unit,
    isLoading: Boolean = false,
    errorMessage: String? = null,
    reminder: String? = null,
    qiblaDirection: Double? = null, // <-- Tambahan poin 6
    onLoad: () -> Unit = {},
    onLoadWithError: () -> Unit = {},
    onCancel: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        Text("Home Screen", style = MaterialTheme.typography.headlineMedium)

        Spacer(Modifier.height(16.dp))

        Text("Pilih Hari:", style = MaterialTheme.typography.labelLarge)
        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(
                selected = selectedDay == -1,
                onClick = { onSelectDay(-1) },
                label = { Text("Kemarin") }
            )
            FilterChip(
                selected = selectedDay == 0,
                onClick = { onSelectDay(0) },
                label = { Text("Hari Ini") }
            )
            FilterChip(
                selected = selectedDay == 1,
                onClick = { onSelectDay(1) },
                label = { Text("Besok") }
            )
        }

        Spacer(Modifier.height(16.dp))

        OutlinedButton(onClick = onSelectToday) {
            Text("Today")
        }

        Spacer(Modifier.height(16.dp))
        Text("Hari terpilih: $selectedDay", style = MaterialTheme.typography.titleMedium)

        Spacer(Modifier.height(16.dp))

        // Kontrol Coroutines (Task D)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = onLoad) { Text("Load") }
            Button(onClick = onLoadWithError) { Text("Load (fail)") }
            Button(onClick = onCancel) { Text("Cancel") }
        }

        Spacer(Modifier.height(8.dp))

        if (isLoading) {
            CircularProgressIndicator()
        }
        errorMessage?.let { msg ->
            Text("Error: $msg", color = MaterialTheme.colorScheme.error)
        }
        reminder?.let { r ->
            Text(r, style = MaterialTheme.typography.bodySmall)
        }
        // Tampilan Qibla Direction (Poin 6)
        qiblaDirection?.let { deg ->
            Text("Qibla direction: $deg°", style = MaterialTheme.typography.bodySmall)
        }

        Spacer(Modifier.height(16.dp))

        // Komponen Prayer Times dari tugas sebelumnya
        PrayerTimesSection(
            state = prayerTimes,
            onRefresh = onRefreshPrayerTimes
        )
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    HomeScreen(
        prayers = samplePrayers,
        selectedDay = 0,
        prayerTimes = PrayerTimesUiState.Success(samplePrayers),
        onRefreshPrayerTimes = {}
    )
}