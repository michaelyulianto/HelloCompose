package com.example.hellocompose

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.hellocompose.ui.theme.HelloComposeTheme

@Composable
fun StudentListScreen(
    students: List<Student>,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        // HEADER
        item {
            Text(
                text = "Daftar Mahasiswa",
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }

        // LIST MAHASISWA
        items(
            items = students,
            key = { student -> student.nim }
        ) { student ->

            StudentCard(
                student = student
            )
        }

        // FOOTER
        item {
            Text(
                text = "Total: ${students.size} mahasiswa",
                style = MaterialTheme.typography.labelMedium,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}

@Preview(
    name = "Student List Light",
    showBackground = true
)
@Composable
fun StudentListScreenLightPreview() {
    HelloComposeTheme {
        StudentListScreen(
            students = studentList
        )
    }
}

@Preview(
    name = "Student List Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun StudentListScreenDarkPreview() {
    HelloComposeTheme(darkTheme = true) {
        StudentListScreen(
            students = studentList
        )
    }
}