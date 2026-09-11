package com.example.hellocompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.hellocompose.ui.theme.HelloComposeTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {

        super.onCreate(
            savedInstanceState
        )

        setContent {

            HelloComposeTheme {

                Surface(
                    modifier =
                        Modifier
                            .fillMaxSize()
                ) {

                    MainScreen()
                }
            }
        }
    }
}

@Composable
fun MainScreen() {

    var currentScreen by
    rememberSaveable {
        mutableIntStateOf(0)
    }

    when (
        currentScreen
    ) {

        0 -> HomeScreen(

            onBmiClick = {
                currentScreen = 1
            },

            onTemperatureClick = {
                currentScreen = 2
            },

            onRegistrationClick = {
                currentScreen = 3
            }
        )

        1 -> BmiScreen(

            onBack = {
                currentScreen = 0
            }
        )

        2 -> TemperatureScreen(

            onBack = {
                currentScreen = 0
            }
        )

        3 -> RegistrationScreen(

            onBack = {
                currentScreen = 0
            }
        )
    }
}

@Composable
fun HomeScreen(
    onBmiClick: () -> Unit,
    onTemperatureClick: () -> Unit,
    onRegistrationClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),

        verticalArrangement =
            Arrangement
                .spacedBy(12.dp)
    ) {

        Text(
            text =
                "Pertemuan 4",

            style =
                MaterialTheme
                    .typography
                    .headlineMedium
        )

        Text(
            text =
                "State Management"
        )

        Button(
            onClick =
                onBmiClick,

            modifier =
                Modifier
                    .fillMaxWidth()
        ) {

            Text(
                "Kalkulator BMI"
            )
        }

        Button(
            onClick =
                onTemperatureClick,

            modifier =
                Modifier
                    .fillMaxWidth()
        ) {

            Text(
                "Konversi Suhu"
            )
        }

        Button(
            onClick =
                onRegistrationClick,

            modifier =
                Modifier
                    .fillMaxWidth()
        ) {

            Text(
                "Form Registrasi"
            )
        }
    }
}