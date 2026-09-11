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
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp

@Composable
fun RegistrationScreen(
    onBack: () -> Unit
) {

    var nama by
    rememberSaveable {
        mutableStateOf("")
    }

    var email by
    rememberSaveable {
        mutableStateOf("")
    }

    var password by
    rememberSaveable {
        mutableStateOf("")
    }

    var confirmPassword by
    rememberSaveable {
        mutableStateOf("")
    }

    var submitted by
    remember {
        mutableStateOf(false)
    }

    val namaValid by remember {

        derivedStateOf {

            nama
                .trim()
                .length >= 3
        }
    }

    val emailValid by remember {

        derivedStateOf {

            email.contains("@") &&
                    email
                        .substringAfter("@")
                        .contains(".")
        }
    }

    val passwordValid by remember {

        derivedStateOf {

            password.length >= 8
        }
    }

    val confirmValid by remember {

        derivedStateOf {

            confirmPassword
                .isNotEmpty() &&
                    confirmPassword ==
                    password
        }
    }

    val formValid by remember {

        derivedStateOf {

            namaValid &&
                    emailValid &&
                    passwordValid &&
                    confirmValid
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        verticalArrangement =
            Arrangement
                .spacedBy(12.dp)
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
                "Form Registrasi",

            style =
                MaterialTheme
                    .typography
                    .headlineMedium
        )

        OutlinedTextField(

            value = nama,

            onValueChange = {

                nama = it
                submitted = false
            },

            modifier =
                Modifier
                    .fillMaxWidth(),

            label = {

                Text(
                    "Nama"
                )
            },

            isError =
                nama.isNotEmpty() &&
                        !namaValid,

            supportingText = {

                if (
                    nama.isNotEmpty() &&
                    !namaValid
                ) {

                    Text(
                        "Nama minimal 3 karakter"
                    )
                }
            },

            singleLine = true
        )

        OutlinedTextField(

            value = email,

            onValueChange = {

                email = it
                submitted = false
            },

            modifier =
                Modifier
                    .fillMaxWidth(),

            label = {

                Text(
                    "Email"
                )
            },

            keyboardOptions =
                KeyboardOptions(
                    keyboardType =
                        KeyboardType.Email
                ),

            isError =
                email.isNotEmpty() &&
                        !emailValid,

            supportingText = {

                if (
                    email.isNotEmpty() &&
                    !emailValid
                ) {

                    Text(
                        "Email tidak valid"
                    )
                }
            },

            singleLine = true
        )

        OutlinedTextField(

            value = password,

            onValueChange = {

                password = it
                submitted = false
            },

            modifier =
                Modifier
                    .fillMaxWidth(),

            label = {

                Text(
                    "Password"
                )
            },

            visualTransformation =
                PasswordVisualTransformation(),

            keyboardOptions =
                KeyboardOptions(
                    keyboardType =
                        KeyboardType.Password
                ),

            isError =
                password
                    .isNotEmpty() &&
                        !passwordValid,

            supportingText = {

                if (
                    password
                        .isNotEmpty() &&
                    !passwordValid
                ) {

                    Text(
                        "Password minimal 8 karakter"
                    )
                }
            },

            singleLine = true
        )

        OutlinedTextField(

            value =
                confirmPassword,

            onValueChange = {

                confirmPassword = it

                submitted = false
            },

            modifier =
                Modifier
                    .fillMaxWidth(),

            label = {

                Text(
                    "Konfirmasi Password"
                )
            },

            visualTransformation =
                PasswordVisualTransformation(),

            keyboardOptions =
                KeyboardOptions(
                    keyboardType =
                        KeyboardType.Password
                ),

            isError =
                confirmPassword
                    .isNotEmpty() &&
                        !confirmValid,

            supportingText = {

                if (
                    confirmPassword
                        .isNotEmpty() &&
                    !confirmValid
                ) {

                    Text(
                        "Password tidak sama"
                    )
                }
            },

            singleLine = true
        )

        Button(
            onClick = {

                submitted = true
            },

            enabled =
                formValid,

            modifier =
                Modifier
                    .fillMaxWidth()
        ) {

            Text(
                "Submit"
            )
        }

        if (
            submitted &&
            formValid
        ) {

            Text(
                text =
                    "Registrasi berhasil!",

                color =
                    MaterialTheme
                        .colorScheme
                        .primary
            )
        }
    }
}