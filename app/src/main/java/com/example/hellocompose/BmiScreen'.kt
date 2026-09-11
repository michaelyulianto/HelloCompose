package com.example.hellocompose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun BmiScreen(
    onBack: () -> Unit
) {

    var berat by rememberSaveable {
        mutableFloatStateOf(60f)
    }

    var tinggi by rememberSaveable {
        mutableFloatStateOf(165f)
    }

    var showResult by rememberSaveable {
        mutableStateOf(false)
    }

    var snackbarTrigger by remember {
        mutableIntStateOf(0)
    }

    val snackbarHostState = remember {
        SnackbarHostState()
    }

    val bmi by remember {
        derivedStateOf {

            val tinggiMeter =
                tinggi / 100f

            berat /
                    (tinggiMeter *
                            tinggiMeter)
        }
    }

    val kategori by remember {
        derivedStateOf {

            when {

                bmi < 18.5f ->
                    "Kurus"

                bmi < 25f ->
                    "Normal"

                bmi < 30f ->
                    "Gemuk"

                else ->
                    "Obesitas"
            }
        }
    }

    val warnaKategori =
        when (kategori) {

            "Kurus" ->
                Color(0xFF1976D2)

            "Normal" ->
                Color(0xFF2E7D32)

            "Gemuk" ->
                Color(0xFFF57C00)

            else ->
                Color(0xFFC62828)
        }

    LaunchedEffect(
        snackbarTrigger
    ) {

        if (
            snackbarTrigger > 0
        ) {

            val snackbarJob =
                launch {

                    snackbarHostState
                        .showSnackbar(
                            message =
                                "Kategori BMI: $kategori",
                            duration =
                                SnackbarDuration.Indefinite
                        )
                }

            delay(3000)

            snackbarHostState
                .currentSnackbarData
                ?.dismiss()

            snackbarJob.cancel()
        }
    }

    Scaffold(

        snackbarHost = {

            SnackbarHost(
                hostState =
                    snackbarHostState
            )
        }

    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    paddingValues
                )
                .padding(16.dp),

            verticalArrangement =
                Arrangement
                    .spacedBy(12.dp)
        ) {

            Button(
                onClick = onBack
            ) {

                Text("← Kembali")
            }

            Text(
                text =
                    "Kalkulator BMI",

                style =
                    MaterialTheme
                        .typography
                        .headlineMedium
            )

            Text(
                text =
                    "Berat: ${berat.toInt()} kg"
            )

            Slider(

                value = berat,

                onValueChange = {

                    berat = it

                    showResult = false
                },

                valueRange =
                    30f..150f
            )

            Text(
                text =
                    "Tinggi: ${tinggi.toInt()} cm"
            )

            Slider(

                value = tinggi,

                onValueChange = {

                    tinggi = it

                    showResult = false
                },

                valueRange =
                    100f..220f
            )

            Row(
                modifier =
                    Modifier
                        .fillMaxWidth(),

                horizontalArrangement =
                    Arrangement
                        .spacedBy(8.dp)
            ) {

                Button(
                    modifier =
                        Modifier
                            .weight(1f),

                    onClick = {

                        showResult =
                            true

                        snackbarTrigger++
                    }
                ) {

                    Text(
                        "Hitung BMI"
                    )
                }

                Button(
                    modifier =
                        Modifier
                            .weight(1f),

                    onClick = {

                        berat = 60f

                        tinggi = 165f

                        showResult =
                            false
                    }
                ) {

                    Text(
                        "Reset"
                    )
                }
            }

            if (showResult) {

                Card(
                    modifier =
                        Modifier
                            .fillMaxWidth(),

                    colors =
                        CardDefaults
                            .cardColors(
                                containerColor =
                                    warnaKategori
                                        .copy(
                                            alpha =
                                                0.15f
                                        )
                            )
                ) {

                    Column(
                        modifier =
                            Modifier
                                .padding(16.dp)
                    ) {

                        Text(
                            text =
                                "BMI: %.1f"
                                    .format(
                                        bmi
                                    ),

                            style =
                                MaterialTheme
                                    .typography
                                    .headlineSmall
                        )

                        Spacer(
                            modifier =
                                Modifier
                                    .height(4.dp)
                        )

                        Text(
                            text =
                                kategori,

                            color =
                                warnaKategori,

                            style =
                                MaterialTheme
                                    .typography
                                    .titleLarge
                        )
                    }
                }
            }

            Spacer(
                modifier =
                    Modifier
                        .height(8.dp)
            )

            Text(
                text =
                    "Tabel Interpretasi BMI",

                style =
                    MaterialTheme
                        .typography
                        .titleLarge
            )

            BmiTable()
        }
    }
}

@Composable
fun BmiTable() {

    Card(
        modifier =
            Modifier
                .fillMaxWidth()
    ) {

        Column(
            modifier =
                Modifier
                    .padding(16.dp)
        ) {

            BmiRow(
                "Kurus",
                "< 18.5"
            )

            HorizontalDivider()

            BmiRow(
                "Normal",
                "18.5 - 24.9"
            )

            HorizontalDivider()

            BmiRow(
                "Gemuk",
                "25.0 - 29.9"
            )

            HorizontalDivider()

            BmiRow(
                "Obesitas",
                "≥ 30"
            )
        }
    }
}

@Composable
fun BmiRow(
    kategori: String,
    nilai: String
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                vertical = 10.dp
            )
    ) {

        Text(
            text = kategori,
            modifier =
                Modifier.weight(1f)
        )

        Text(
            text = nilai
        )
    }
}