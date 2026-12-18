package com.example.mvvmvedurumyonetimi.ders5.kumbara


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun AkilliKumbaraEkrani(
    modifier: Modifier = Modifier,
    viewModel: AkilliKumbaraViewModel = viewModel()
) {
    // Örnek görünüm için geçici liste (KumbaraViewModel bağlanınca burası kaldırılacak)
    val toplamBirikim by viewModel.toplamBirikim.collectAsState()
    val hedefTutar by viewModel.hedefTutar.collectAsState()
    val kalanTutar by viewModel.kalanTutar.collectAsState()

    val durumMesaji by viewModel.durumMesaji.collectAsState()
    val hedefMetni by viewModel.hedefMetni.collectAsState()
    val aciklamaMetni by viewModel.aciklamaMetni.collectAsState()
    val tutarMetni by viewModel.tutarMetni.collectAsState()
    val hareketListesi by viewModel.hareketListesi.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(
            text = "💰 Akıllı Kumbaram",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(12.dp))

        // 1. Birikim ve Hedef Özet Kartı
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Toplam Birikim",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Text(
                    text = "$toplamBirikim TL",
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Hedef:$hedefTutar TL  •  Kalan: $kalanTutar TL",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = durumMesaji,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // 2. Hedef Belirleme Satırı
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = hedefMetni, // KumbaraViewModel ile hedefMetni olarak bağlanacak
                onValueChange = { viewModel.hedefMetniDegisti(it) },
                label = { Text("Hedef Tutar (TL)") },
                placeholder = { Text("Örn:1500") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier.weight(1f)
            )

            Button(
                onClick = { viewModel.hedefKoy() }
            ) {
                Text("Hedef Koy")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // 3. Para Ekleme / Harcama Girişleri
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = aciklamaMetni,
                onValueChange = { viewModel.aciklamaDegisti(it) },
                label = { Text("Açıklama") },
                placeholder = { Text("Örn: Harçlık") },
                singleLine = true,
                modifier = Modifier.weight(1.4f)
            )

            OutlinedTextField(
                value = tutarMetni,
                onValueChange = { viewModel.tutarMetniDegisti(it) },
                label = { Text("Tutar (TL)") },
                placeholder = { Text("100") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // 4. İşlem Butonları
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { viewModel.paraEkle() },
                modifier = Modifier.weight(1f)
            ) {
                Text("+ Ekle")
            }

            OutlinedButton(
                onClick = { viewModel.parHarca() },
                modifier = Modifier.weight(1f)
            ) {
                Text("- Harca")
            }

            OutlinedButton(
                onClick = { viewModel.tumListeyiSifirla() }
            ) {
                Text("Sıfırla")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "📋 İşlem Geçmişi",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        // 5. Hareket Listesi (LazyColumn)
        if (hareketListesi.isEmpty()) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Henüz kumbara hareketi yok.\nYukarıdan para ekleyebilirsiniz.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(hareketListesi) { hareket ->
                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${hareket.id}-${hareket.aciklama}",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(
                                    text = if (hareket.eklemeMi) {
                                        "${hareket.tutar} Tl"
                                    } else {
                                        "${hareket.tutar}Tl"
                                    },
                                    fontSize = 14.sp,
                                    color = if (hareket.eklemeMi) {
                                        Color(0xFF4CAF50)
                                    } else {
                                        Color(0xFFE91E63)
                                    }
                                )
                            }

                            IconButton(
                                onClick = { viewModel.hareketiSil(hareket) }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = "Hareketi Sil",
                                    tint = MaterialTheme.colorScheme.error
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}


