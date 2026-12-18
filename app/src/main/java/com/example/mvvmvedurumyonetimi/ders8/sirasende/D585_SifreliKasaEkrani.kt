package com.leadercoders.mym_m5mvvmvedurumyonetimi.ders8.alistirma

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun D585_SifreliKasaEkrani(
    modifier: Modifier = Modifier,
    viewModel: KasaViewModel = viewModel()
) {
    val girilenSifre by viewModel.girilenSfre.collectAsState()
    val kasaAcikmi by viewModel.kasaAcikmi.collectAsState()
    val hataliDenemeSayisi by viewModel.hataliDenemeSayisi.collectAsState()

    val snackbarHostState = remember { SnackbarHostState() }

    // Buraya SnackbarHostState ve LaunchedEffect(Unit) eklenecek
    LaunchedEffect(Unit){
        viewModel.bildirimOlayi.collect{gelenMesaj->
            snackbarHostState.showSnackbar(gelenMesaj)
        }
    }
    Scaffold(
        modifier = modifier,
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState) { data ->
                Snackbar(
                    snackbarData = data,
                    contentColor = Color.Black,
                    containerColor = Color.White,
                    shape = RoundedCornerShape(12.dp)
                )
            }
        }

    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "🔐 Şifreli Kasa",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Kasa Durum Kartı (KasaViewModel -> kasaAcikMi ve hataliDenemeSayisi ile bağlanacak)
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    if (kasaAcikmi){
                        Text(
                            text = "Kasa Açık",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Tebrikler Başardın ",
                            fontSize = 15.sp,
                            textAlign = TextAlign.Center
                        )
                    }else{
                        Text(
                            text = "Kasa Kilitli",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Hatalı deneme: $hataliDenemeSayisi ",
                            fontSize = 15.sp,
                            textAlign = TextAlign.Center
                        )
                    }

                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = girilenSifre, // KasaViewModel -> girilenSifre bağlanacak
                onValueChange = { viewModel.sifreDegisti(it) },
                label = { Text("PIN Kodu (4 Hane)") },
                placeholder = { Text("Örn: 1453") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {viewModel.sifreKontrolEt()},
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("🔓 Kasayı Aç")
            }

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedButton(
                onClick = { viewModel.kasayiKilitle()},
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("🔒 Kasayı Kilitle")
            }
        }
    }
}