package com.example.shalatku

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LogScreen(
    donePrayers: List<String>,
    completedRounds: Int,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Activity Log",
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            text = "Prayers completed today: ${donePrayers.size} (${if (donePrayers.isEmpty()) "None yet" else donePrayers.joinToString(", ")})",
            style = MaterialTheme.typography.bodyLarge
        )
        Text(
            text = "Tasbih rounds completed: $completedRounds",
            style = MaterialTheme.typography.bodyLarge
        )
    }
}