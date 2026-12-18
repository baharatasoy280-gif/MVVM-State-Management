
package com.leadercoders.mym_m5mvvmvedurumyonetimi.ders8.alistirma

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class KasaViewModel : ViewModel() {
    private val _girilenSifre = MutableStateFlow("")
    val girilenSfre: StateFlow<String> = _girilenSifre.asStateFlow()

    private val _kasaAcikmi = MutableStateFlow(false)
    val kasaAcikmi: StateFlow<Boolean> = _kasaAcikmi.asStateFlow()

    private val _hataliDenemeSayisi = MutableStateFlow(0)
    val hataliDenemeSayisi: StateFlow<Int> = _hataliDenemeSayisi.asStateFlow()

    private val _bildirirmOlayi = MutableSharedFlow<String>()
    val bildirimOlayi: SharedFlow<String> = _bildirirmOlayi.asSharedFlow()



    fun sifreKontrolEt() {
        val sifre = _girilenSifre.value.trim()
        viewModelScope.launch {
            if (sifre.isBlank()) {
                _bildirirmOlayi.emit("⚠️ Lütfen 4 haneli şifreyi girin")
            } else if (sifre == "1453") {
                _kasaAcikmi.value = true
                _girilenSifre.value = ""
                _bildirirmOlayi.emit("🔓 Şifre doğru kasa açıldı")
            }else{
                _hataliDenemeSayisi.value +=1
                _girilenSifre.value = ""
                _bildirirmOlayi.emit("Hatalı şifre girdiniz")

            }
        }
    }

    fun kasayiKilitle(){
        _kasaAcikmi.value = false
        _hataliDenemeSayisi.value = 0
        viewModelScope.launch {
            _bildirirmOlayi.emit("🔒Kasa tekrar kitlendi")
        }
    }

    fun sifreDegisti(yeniMetin: String){
        _girilenSifre.value = yeniMetin
    }


}