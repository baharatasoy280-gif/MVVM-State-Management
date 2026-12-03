package com.example.mvvmvedurumyonetimi.ders4.sirasende

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class SepetViewModel : ViewModel() {


    private val _urunAdi = MutableStateFlow("")
    val urunAdi: StateFlow<String> = _urunAdi.asStateFlow()

    private val _urunFiyati = MutableStateFlow("")
    val urunFiyati: StateFlow<String> = _urunFiyati.asStateFlow()

    private val _toplamTutar = MutableStateFlow(0.0)
    val toplamTutar: StateFlow<Double> = _toplamTutar.asStateFlow()


    private val _sepetListesi = MutableStateFlow<List<SepetUrunu>>(emptyList())

    val sepetListesi: StateFlow<List<SepetUrunu>> = _sepetListesi

    private var sayac = 1

    fun urunAdiDegistir(yeniAd: String) {
        _urunAdi.value = yeniAd
    }

    fun urunFiyatiDegistir(yeniFiyat: String) {
        _urunFiyati.value = yeniFiyat

    }


    fun urunEkle() {
        val ad = _urunAdi.value
        val fiyat = _urunFiyati.value.toDoubleOrNull()

        if (fiyat != null) {
            if (ad.isNotBlank() && fiyat > 0.0) {
                val yeniUrun = SepetUrunu(id = sayac++, ad = ad, fiyat = fiyat)
                val guncelUrun = _sepetListesi.value.toMutableList()
                guncelUrun.add(yeniUrun)
                _sepetListesi.value = guncelUrun

                toplamTutarHesapla(guncelUrun)

                _urunAdi.value = ""
                _urunFiyati.value = ""

            }
        }
    }

    fun toplamTutarHesapla(liste: List<SepetUrunu>) {

        var toplam = 0.0
        for (urun in liste) {
            toplam += urun.fiyat

        }
        _toplamTutar.value = toplam
    }

    fun urunSil(silinecekUrun: SepetUrunu) {
        val guncelListe = _sepetListesi.value.toMutableList()

        guncelListe.remove(silinecekUrun)
        _sepetListesi.value = guncelListe

        toplamTutarHesapla(guncelListe)

    }

}