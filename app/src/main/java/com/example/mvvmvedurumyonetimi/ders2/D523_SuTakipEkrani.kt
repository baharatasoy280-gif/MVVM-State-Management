package com.example.mvvmvedurumyonetimi.ders2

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
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun D523_SuTakipEkrani(
    modifier: Modifier = Modifier,
    viewModel: D522_SuTakipViewModel = viewModel()
) {
    val bardakSayisi by viewModel.icilenBardak.collectAsState()
    val hedefTamamlandimi = bardakSayisi >= viewModel.gunlukhedef
    val kalanBardak = viewModel.gunlukhedef - bardakSayisi
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                if (hedefTamamlandimi) Color(0xFFB2E8A6) else Color(0xFFAFD1D9)
            )


        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = " $bardakSayisi /${viewModel.gunlukhedef} Bardak",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (hedefTamamlandimi) Color.Red else Color.Black
                )
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    text = if (hedefTamamlandimi) {
                        "🎉Tebrikler! Günlük hedefe uleştın"
                    } else {
                        "Hedefe $kalanBardak bardak kaldı "
                    },
                    fontSize = 16.sp
                )
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
        Button(
            onClick = { viewModel.bardakEkle() },
            modifier = Modifier.fillMaxWidth()

        ) {
            Text(" \uD83D\uDCA71 bardak su içtim")

        }
        Spacer(modifier = Modifier.height(10.dp))
        OutlinedButton(
            onClick = { viewModel.sifirla() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Günü Sıfırla")
        }

    }


}

