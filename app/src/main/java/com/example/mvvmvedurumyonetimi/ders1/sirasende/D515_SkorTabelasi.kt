package com.example.mvvmvedurumyonetimi.ders1

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mvvmvedurumyonetimi.ders1.sirasende.SkorViewModel

@Composable
fun D515_SkorTabelasi(modifier: Modifier = Modifier, viewModel: SkorViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween

    ) {


    }
    Text(" \uD83C\uDFC0 Canlı Skor Tabelası", fontSize = 24.sp, fontWeight = FontWeight.Bold)

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),



        ) {

            Text("${viewModel.evSahibiSkor},", fontSize = 18.sp, fontWeight = FontWeight.Bold)

            Button(onClick = {}) {
                Text("+1 puan")

            }
            Button(onClick = {}) {
                Text("+2 puan")

            }


        }


    }
    Spacer(modifier = Modifier)



}

