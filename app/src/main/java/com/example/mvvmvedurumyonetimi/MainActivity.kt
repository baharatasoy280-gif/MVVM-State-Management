package com.example.mvvmvedurumyonetimi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.mvvmvedurumyonetimi.ders10.SayiTahminEkrani

import com.example.mvvmvedurumyonetimi.ders5.kumbara.AkilliKumbaraEkrani
import com.example.mvvmvedurumyonetimi.ders6.D564_HavaDurumuEkrani
import com.example.mvvmvedurumyonetimi.ders6.sirasende.D565_ZarAtmaSimulatoru
import com.example.mvvmvedurumyonetimi.ders7.D574_HavaDurumuEkrani
import com.example.mvvmvedurumyonetimi.ders7.sirasende.D575_SihirliKureEkrani
import com.example.mvvmvedurumyonetimi.ders8.D584_KuponEkrani
import com.example.mvvmvedurumyonetimi.ders9.D594_GirisEkrani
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

                    // D545_AlisverisSepeti(modifier = Modifier.padding(innerPadding))

                    //   AkilliKumbaraEkrani(modifier = Modifier.padding(innerPadding))
                    //Ders 6
                    //    D564_HavaDurumuEkrani(modifier = Modifier.padding(innerPadding))
                    //   D565_ZarAtmaSimulatoru(modifier = Modifier.padding(innerPadding))
                    //Ders 7
                    // D574_HavaDurumuEkrani(modifier = Modifier.padding(innerPadding))

                    //   D575_SihirliKureEkrani(modifier = Modifier.padding(innerPadding))
                    //Ders 8
                    //  D584_KuponEkrani(modifier = Modifier.padding(innerPadding))
                //    D585_SifreliKasaEkrani(modifier = Modifier.padding(innerPadding))
                    //Ders 9
                //    D594_GirisEkrani(modifier = Modifier.padding(innerPadding))
                 //   D594_GirisEkrani(modifier = Modifier.padding(innerPadding))
                    //Ders 10
                    SayiTahminEkrani(modifier = Modifier.padding(innerPadding))


                }
            }
        }
    }
}
