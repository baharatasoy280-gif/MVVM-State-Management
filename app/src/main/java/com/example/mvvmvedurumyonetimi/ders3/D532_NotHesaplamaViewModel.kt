package com.example.mvvmvedurumyonetimi.ders3

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class D532_NotHesaplamaViewModel : ViewModel() {
    private val _birinciNot = MutableStateFlow("")
    val birinciNot: StateFlow<String> = _birinciNot.asStateFlow()

    private val _ikinciNot = MutableStateFlow("")
    val ikinciNot: StateFlow<String> = _ikinciNot.asStateFlow()

    private val _ortalamaSonuc = MutableStateFlow("-")
    val ortalamaSonuc: StateFlow<String> = _ortalamaSonuc.asStateFlow()

    private val _durumMesaji = MutableStateFlow("Notları girip hesaplayın")
    val durumMesaji: StateFlow<String> = _durumMesaji.asStateFlow()

    fun birinciNotDegisti(yeniDeger: String) {
        _birinciNot.value = yeniDeger

    }

    fun ikinciNotDegisti(yeniDeger: String) {
        _ikinciNot.value = yeniDeger

    }


    fun ortalam0aHesapla() {
        val not1 = _birinciNot.value.toDoubleOrNull()
        val not2 = _ikinciNot.value.toDoubleOrNull()

        if (not1 == null || not2 == null) {
            _ortalamaSonuc.value = "-"
            _durumMesaji.value = "Lütfen geçerli sayılar girin!"
            return
        }

        val ort = (not1 + not2) / 2.0
        _ortalamaSonuc.value = "$ort"
        _durumMesaji.value = if (ort >= 50) "Geçti " else "Kaldı"

    }

    fun temizle() {
        _birinciNot.value = ""
        _ikinciNot.value = ""
        _ortalamaSonuc.value = "-"
        _durumMesaji.value = "Notları girip hesaplayın"
    }


}