package com.example.mvvmvedurumyonetimi.ders2.sirasende

import android.R
import androidx.compose.ui.Modifier

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
// import androidx.compose.runtime.collectAsState
// import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun D525_KarakterSayaci(
    modifier: Modifier = Modifier,
    viewModel: KarakterSayaciViewModel = viewModel()

) {
    val metin by viewModel.metin.collectAsState()
    val karakterSayisi = metin.length
    val kalanKarakter = viewModel.maksimumKarakter - karakterSayisi
    val sinirAsildimi = karakterSayisi > viewModel.maksimumKarakter
    val siniraYaklastimi = karakterSayisi in 121..140


    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "✍️ Canlı Karakter Sayacı",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(top = 12.dp, bottom = 20.dp)
        )

        OutlinedTextField(
            value = metin,
            onValueChange = { klavyedenGelen -> viewModel.metinGuncelle(klavyedenGelen) },
            label = { Text("Gönderi Metniniz ") },
            placeholder = { Text("Düşüncelerini buraya yaz") },
            singleLine = false,
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor =
                    when {
                        sinirAsildimi -> Color(0xFFDE9898)
                        siniraYaklastimi -> Color(0xFFCCC699)
                        else -> Color(0xFF93BE96)
                    }

            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "$karakterSayisi / ${viewModel.maksimumKarakter} Karakter",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (sinirAsildimi) Color.Red else Color.White
                    )


                    Text(
                        text = "Kalan: $kalanKarakter",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = if (sinirAsildimi) Color.Red else Color.White
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = when {
                        sinirAsildimi ->"⚠\uFE0F 140 karakter sınırına ulaştınız"
                        siniraYaklastimi ->"⌛ karakter sınırına yaklaşıyorsunuz"
                        else->"Yazmaya devam edebilirsiniz"
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedButton(
            onClick = {viewModel.metniTemizle() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "🗑️ Metni Temizle",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}



