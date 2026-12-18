package com.example.mvvmvedurumyonetimi.ders7.sirasende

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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun D575_SihirliKureEkrani(
    modifier: Modifier = Modifier,
    viewModel: KureViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val soruMetni by viewModel.soruMetni.collectAsState()
    val durum = uiState

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "🔮 Sihirli Küre",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = soruMetni, // KureViewModel -> soruMetni bağlanacak
            onValueChange = { viewModel.soruDegisti(it) },
            label = { Text("Sorunu yaz...") },
            placeholder = { Text("Örn: Yarın sınav kolay olacak mı?") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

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
                when(durum){
                    KureUiState.Baslangic->{
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Aklındaki soruyu yaz ve küreye sor!",
                            fontSize = 16.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                        KureUiState.Dusunuyor -> {
                            CircularProgressIndicator()
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = "Düşünüyorum...",
                                fontSize = 16.sp,
                                textAlign = TextAlign.Center
                            )
                    }
                    is KureUiState.Cevap -> {
                        Text(
                            text = "${durum.metin}",
                            fontSize = 25.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFA85252)
                        )
                    }
                    is KureUiState.Hata -> {
                        Text(
                            text = "${durum.mesaj}",
                            fontSize = 25.sp,
                            fontWeight = FontWeight.Bold,

                        )

                    }
                }

            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { viewModel.kureyeSor() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("🔮 Sihirli Küreye Sor")
        }
    }
}
