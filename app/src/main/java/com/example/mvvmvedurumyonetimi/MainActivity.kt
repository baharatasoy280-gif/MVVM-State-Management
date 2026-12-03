package com.example.mvvmvedurumyonetimi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier

import com.example.mvvmvedurumyonetimi.ders2.sirasende.D525_KarakterSayaci
import com.example.mvvmvedurumyonetimi.ders3.sirasende.D535_BmiHesaplayici_
import com.example.mvvmvedurumyonetimi.ders4.D543_GorevListesiEkrani
import com.example.mvvmvedurumyonetimi.ders4.D544_GorevListesiEkrani
import com.example.mvvmvedurumyonetimi.ders4.sirasende.D545_AlisverisSepeti
import com.example.mvvmvedurumyonetimi.ui.theme.GR01_MYM_M5_MVVMveDurumYonetimiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GR01_MYM_M5_MVVMveDurumYonetimiTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Ders 1
                    //                  D512_EkranDondurmeVeVeriKaybi(modifier = Modifier.padding(innerPadding))

                    //      D514_SayacEkrani(modifier = Modifier.padding(innerPadding))

                    //                   Ders- 2
                    //                  D523_SuTakipEkrani(modifier = Modifier.padding(innerPadding))

                    //                   D525_KarakterSayaci(modifier = Modifier.padding(innerPadding))

                    //                     Ders-3
                    //    D534_NotHesaplamaEkrani(modifier = Modifier.padding(innerPadding))

                    //  D535_BmiHesaplayici_(modifier = Modifier.padding(innerPadding))
                    //    D543_GorevListesiEkrani(modifier = Modifier.padding(innerPadding))
                    //   D544_GorevListesiEkrani(modifier = Modifier.padding(innerPadding))

                    D545_AlisverisSepeti(modifier = Modifier.padding(innerPadding))


                }
            }
        }
    }
}
