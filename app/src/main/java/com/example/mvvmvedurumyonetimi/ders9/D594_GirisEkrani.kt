package com.example.mvvmvedurumyonetimi.ders9

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.flow.collect

@Composable
fun D594_GirisEkrani(
    modifier: Modifier = Modifier,
    viewModel: GirisViewModel = viewModel()
) {

    val email by viewModel.email.collectAsState()
    val sifre by viewModel.sifre.collectAsState()
    val emailHataMesaji by viewModel.emailHataMesaji.collectAsState()
    val sifreataMesaji by viewModel.sifreHataMesaji.collectAsState()
    val isFormValid by viewModel.isFormValid.collectAsState()

    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(Unit) {
        viewModel.bildirimOlayi.collect { bildirim ->
            snackbarHostState.showSnackbar(bildirim)

        }
    }

    Scaffold(
        modifier = modifier,
        snackbarHost = { SnackbarHost(snackbarHostState) }


    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            Text(
                text = "🔐 Hesaba Giriş Yap",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = email,
                onValueChange = { viewModel.emailDegisti(it) },
                label = { Text("E-posta") },
                placeholder = { Text("Örn: ali@mail.com") },
                singleLine = true,
                isError = emailHataMesaji.isNotEmpty(),
                supportingText = {
                    if (emailHataMesaji.isNotEmpty()) {
                        Text(emailHataMesaji)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(14.dp))

            OutlinedTextField(
                value = sifre,
                onValueChange = { viewModel.sifreDegisti(it) },
                label = { Text("Şifre") },
                placeholder = { Text("En az 6 karakter") },
                singleLine = true,
                isError = sifreataMesaji.isNotEmpty(),
                supportingText = {
                    if (sifreataMesaji.isNotEmpty()) {
                        Text(sifreataMesaji)
                    }

                },

                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = { viewModel.girisYap()},
               enabled = isFormValid,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Giriş Yap")
            }
        }
    }
}