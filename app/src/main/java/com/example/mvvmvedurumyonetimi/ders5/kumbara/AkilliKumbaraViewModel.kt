package com.example.mvvmvedurumyonetimi.ders5.kumbara

import androidx.lifecycle.ViewModel
import com.example.mvvmvedurumyonetimi.ders5.model.KumbaraHareketi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class AkilliKumbaraViewModel : ViewModel() {
    private var siradakiId = 1

    //1.Kumbara Ve Durum Mesajlari
    private val _toplamBirikim = MutableStateFlow(0)
    val toplamBirikim: StateFlow<Int> = _toplamBirikim.asStateFlow()

    private val _hedefTutar = MutableStateFlow(1500)
    val hedefTutar: StateFlow<Int> = _hedefTutar.asStateFlow()

    private val _kalanTutar = MutableStateFlow(1500)
    val kalanTutar: StateFlow<Int> = _kalanTutar.asStateFlow()

    private val _durumMesaji = MutableStateFlow("Hedefe 1500 Tl kaldı")
    val durumMesaji: StateFlow<String> = _durumMesaji.asStateFlow()

    //2.TextField Metin Durumları
    private val _hedefMetni = MutableStateFlow("1500")
    val hedefMetni: StateFlow<String> = _hedefMetni.asStateFlow()

    private val _aciklamaMetni = MutableStateFlow("1500")
    val aciklamaMetni: StateFlow<String> = _aciklamaMetni.asStateFlow()

    private val _tutarmetni = MutableStateFlow("")
    val tutarMetni: StateFlow<String> = _tutarmetni.asStateFlow()


    //3.İşlem Geçmişi Listesi
    private val _hareketListesi = MutableStateFlow<List<KumbaraHareketi>>(emptyList())
    val hareketListesi: StateFlow<List<KumbaraHareketi>> = _hareketListesi.asStateFlow()

    //Kullanıcı Girdi Eventleri
    fun hedefMetniDegisti(yeniMetin: String) {
        _hedefMetni.value = yeniMetin

    }

    fun aciklamaDegisti(yeniMetin: String) {
        _aciklamaMetni.value = yeniMetin

    }

    fun tutarMetniDegisti(yeniMetin: String) {
        _tutarmetni.value = yeniMetin

    }

    fun hedefKoy() {
        val yeniHedef = _hedefMetni.value.toIntOrNull()
        if (yeniHedef == null || yeniHedef <= 0) return
        _hedefTutar.value = yeniHedef
        _hedefMetni.value = ""
        bakiyeVeDurumuHesapla()
    }

    fun paraEkle() {
        val yeniAciklama = _aciklamaMetni.value.trim()
        val yeniTutar = _tutarmetni.value.toIntOrNull()

        val aciklama = if (yeniAciklama.isBlank()) {
            "Para Eklendi"
        } else {
            yeniAciklama

        }

        if (yeniTutar == null || yeniTutar <= 0) return
        val yeniKumbaraHareketi = KumbaraHareketi(
            id = siradakiId,
            aciklama = aciklama,
            tutar = yeniTutar,
            eklemeMi = true
        )
        siradakiId++

        val guncelListe = _hareketListesi.value.toMutableList()
        guncelListe.add(yeniKumbaraHareketi)
        _hareketListesi.value = guncelListe

        _aciklamaMetni.value = ""
        _tutarmetni.value = ""
        bakiyeVeDurumuHesapla()


    }

    fun parHarca() {
        val yeniAciklama = _aciklamaMetni.value.trim()
        val yeniTutar = _tutarmetni.value.toIntOrNull()

        val aciklama = if (yeniAciklama.isBlank()) {
            "Harcama Yapıldı"
        } else {
            yeniAciklama

        }

        if (yeniTutar == null || yeniTutar <= 0) return
        if (yeniTutar > _toplamBirikim.value) return
        val yeniKumbaraHareketi = KumbaraHareketi(
            id = siradakiId,
            aciklama = aciklama,
            tutar = yeniTutar,
            eklemeMi = false
        )
        siradakiId++

        val guncelListe = _hareketListesi.value.toMutableList()
        guncelListe.add(yeniKumbaraHareketi)
        _hareketListesi.value = guncelListe

        _aciklamaMetni.value = ""
        _tutarmetni.value = ""
        bakiyeVeDurumuHesapla()

    }

    fun tumListeyiSifirla() {
        _hareketListesi.value = emptyList()
        bakiyeVeDurumuHesapla()

    }

    fun hareketiSil(silinecekHareket: KumbaraHareketi) {
        val guncelListe = _hareketListesi.value.toMutableList()
        guncelListe.remove(silinecekHareket)
        _hareketListesi.value = guncelListe
        bakiyeVeDurumuHesapla()

    }

    fun bakiyeVeDurumuHesapla() {
        var toplam = 0
        for (hareket in _hareketListesi.value) {
            if (hareket.eklemeMi) {
                toplam = toplam + hareket.tutar
            } else {
                toplam = toplam - hareket.tutar
            }
        }
        if (toplam < 0) {
            toplam = 0
        }
        _toplamBirikim.value = toplam

        val kalan = _hedefTutar.value - toplam
        _kalanTutar.value = kalan

        if (kalan <= 0) {
            _durumMesaji.value = "Tebrikler! Hedefine ulaştın"
        } else {
            _durumMesaji.value = "Hedefe $kalan TL kaldı"
        }

    }

}



