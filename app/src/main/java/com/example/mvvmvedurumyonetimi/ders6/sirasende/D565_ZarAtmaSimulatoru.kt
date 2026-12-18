package com.example.mvvmvedurumyonetimi.ders6.sirasende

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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun D565_ZarAtmaSimulatoru(
    modifier: Modifier = Modifier,
    viewModel: ZarViewModel = viewModel()
) {
    val uiState by viewModel.zarUI.collectAsState()
    val durum = uiState
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "🎲 Zar Atma Simülatörü",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Zarın Ruh Hali (UI State) Kartı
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
                when (durum) {
                    ZarUiState.Yukleniyor -> {
                        CircularProgressIndicator()
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "🎲Zar avcunuzda sallanıyor",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                    }

                    is ZarUiState.Basarili -> {
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "🎲${durum.zarDegeri}",
                            fontSize = 48.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF4C9A4F)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("Atış Başarılı")

                    }

                    is ZarUiState.Hata -> {
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "${durum.mesaj}",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFFCB3131)

                        )
                    }

                }

            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        OutlinedButton(
            onClick = { viewModel.zariSalla() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("🤲 Zarı Salla")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = { viewModel.zariAt() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("🎲 Zarı Bırak (At)")
        }
    }
}
