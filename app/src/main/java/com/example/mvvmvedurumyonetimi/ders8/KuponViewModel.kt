package com.example.mvvmvedurumyonetimi.ders8

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class KuponViewModel : ViewModel() {
    private val _kuponKodu = MutableStateFlow("")
    val kuponKodu: StateFlow<String> = _kuponKodu.asStateFlow()

    private val _mesajOlayi = MutableSharedFlow<String>()
    val mesajOlayi: SharedFlow<String> = _mesajOlayi.asSharedFlow()

    fun kuponKoduDegisti(yeniKod: String) {
        _kuponKodu.value = yeniKod

    }

    fun kuponUygula() {
        val girilenDeger = _kuponKodu.value.trim()
        viewModelScope.launch {
            if (girilenDeger == "INDIRIM50") {
                _mesajOlayi.emit("Tebrikler! %50 indirim kazandınız")
            }else{
                _mesajOlayi.emit("Geçersiz kupon kodu girdiniz")
            }
        }
    }

}