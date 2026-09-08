package com.example.hellocompose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun StudentCard(
    student: Student,
    modifier: Modifier = Modifier
) {
    val ipkColor = when {
        student.ipk >= 3.50 -> MaterialTheme.colorScheme.primary
        student.ipk >= 3.00 -> MaterialTheme.colorScheme.tertiary
        else -> MaterialTheme.colorScheme.error
    }

    ElevatedCard(
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = student.nama,
                    style = MaterialTheme.typography.bodyLarge
                )

                Text(
                    text = student.nim,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Text(
                    text = student.prodi,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Text(
                text = "IPK %.2f".format(student.ipk),
                style = MaterialTheme.typography.titleMedium,
                color = ipkColor
            )
        }
    }
}