package com.example.mvvmvedurumyonetimi.ders6

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun D564_HavaDurumuEkrani(
    modifier: Modifier = Modifier,
    viewModel: HavaDurumuViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val durum = uiState
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "🌤️ Hava Durumu Simülatörü",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Ekranın Ruh Hali (UI State) Kartı
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                when(durum) {
                    HavaUIState.Yukleniyor -> {
                        CircularProgressIndicator()
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Hava durumu aranıyor...",
                            fontSize = 16.sp,
                            textAlign = TextAlign.Center
                        )
                    }

                    is HavaUIState.Basarili -> {
                        Text(
                            text = "${durum.derece}°C",
                            fontSize = 40.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = durum.durum,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    is HavaUIState.Hata -> {
                        Text(
                            text = "🛑 ${durum.mesaj}",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }

            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        // Durum Test Butonları
        OutlinedButton(
            onClick = { viewModel.yukleniyorYap() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("⏳ Yükleniyor Yap")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = { viewModel.HavaDurumunuGetir() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("☀️ Hava Durumunu Getir (Başarılı)")
        }

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedButton(
            onClick = { viewModel.hataOlustur() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("⚠️ Bağlantı Hatası Ver")
        }
    }
}
