package com.example.hellocompose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

enum class TemperatureUnit {

    CELSIUS,
    FAHRENHEIT,
    KELVIN
}

@Composable
fun TemperatureScreen(
    onBack: () -> Unit
) {

    var sourceText by
    rememberSaveable {
        mutableStateOf("")
    }

    var sourceUnit by
    rememberSaveable {
        mutableStateOf(
            TemperatureUnit
                .CELSIUS
        )
    }

    val celsius by remember {

        derivedStateOf {

            val value =
                sourceText
                    .toDoubleOrNull()

            if (value == null) {

                null

            } else {

                when (
                    sourceUnit
                ) {

                    TemperatureUnit.CELSIUS ->
                        value

                    TemperatureUnit.FAHRENHEIT ->
                        (value - 32) *
                                5 / 9

                    TemperatureUnit.KELVIN ->
                        value -
                                273.15
                }
            }
        }
    }

    val fahrenheit by remember {

        derivedStateOf {

            celsius?.let {

                (it * 9 / 5) + 32
            }
        }
    }

    val kelvin by remember {

        derivedStateOf {

            celsius?.let {

                it + 273.15
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        verticalArrangement =
            Arrangement
                .spacedBy(16.dp)
    ) {

        Button(
            onClick = onBack
        ) {

            Text(
                "← Kembali"
            )
        }

        Text(
            text =
                "Kalkulator Konversi Suhu",

            style =
                MaterialTheme
                    .typography
                    .headlineMedium
        )

        Text(
            text =
                "Isi salah satu field. Field lainnya akan terisi otomatis."
        )

        TemperatureField(

            label =
                "Celsius (°C)",

            value =
                when {

                    sourceText
                        .isBlank() ->
                        ""

                    sourceUnit ==
                            TemperatureUnit.CELSIUS ->
                        sourceText

                    else ->
                        formatTemperature(
                            celsius
                        )
                },

            onValueChange = {

                sourceUnit =
                    TemperatureUnit
                        .CELSIUS

                sourceText = it
            }
        )

        TemperatureField(

            label =
                "Fahrenheit (°F)",

            value =
                when {

                    sourceText
                        .isBlank() ->
                        ""

                    sourceUnit ==
                            TemperatureUnit.FAHRENHEIT ->
                        sourceText

                    else ->
                        formatTemperature(
                            fahrenheit
                        )
                },

            onValueChange = {

                sourceUnit =
                    TemperatureUnit
                        .FAHRENHEIT

                sourceText = it
            }
        )

        TemperatureField(

            label =
                "Kelvin (K)",

            value =
                when {

                    sourceText
                        .isBlank() ->
                        ""

                    sourceUnit ==
                            TemperatureUnit.KELVIN ->
                        sourceText

                    else ->
                        formatTemperature(
                            kelvin
                        )
                },

            onValueChange = {

                sourceUnit =
                    TemperatureUnit
                        .KELVIN

                sourceText = it
            }
        )
    }
}

@Composable
fun TemperatureField(
    label: String,
    value: String,
    onValueChange:
        (String) -> Unit
) {

    OutlinedTextField(

        value = value,

        onValueChange = {

            if (
                it.isBlank() ||
                it.matches(
                    Regex(
                        "-?\\d*(\\.\\d*)?"
                    )
                )
            ) {

                onValueChange(
                    it
                )
            }
        },

        modifier =
            Modifier
                .fillMaxWidth(),

        label = {

            Text(
                label
            )
        },

        keyboardOptions =
            KeyboardOptions(
                keyboardType =
                    KeyboardType.Decimal
            ),

        singleLine = true
    )
}

fun formatTemperature(
    value: Double?
): String {

    return value?.let {

        "%.2f".format(
            it
        )

    } ?: ""
}