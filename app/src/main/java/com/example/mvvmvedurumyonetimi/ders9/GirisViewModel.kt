package com.example.mvvmvedurumyonetimi.ders9

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class GirisViewModel : ViewModel() {

    private val _email = MutableStateFlow("")
    val email: StateFlow<String> = _email.asStateFlow()

    private val _sifre = MutableStateFlow("")
    val sifre: StateFlow<String> = _sifre.asStateFlow()

    private val _bildirimOlayi = MutableSharedFlow<String>()
    val bildirimOlayi: SharedFlow<String> = _bildirimOlayi.asSharedFlow()

    private val _emailHataMesaji = MutableStateFlow("")
    val emailHataMesaji: StateFlow<String> = _emailHataMesaji.asStateFlow()

    private val _sifreHataMesaji = MutableStateFlow("")
    val sifreHataMesaji: StateFlow<String> = _sifreHataMesaji.asStateFlow()


    private val _isFormValid = MutableStateFlow(false)
    val isFormValid: StateFlow<Boolean> = _isFormValid


    fun emailDegisti(yeniEmail: String) {
        _email.value = yeniEmail
        formuDogrula()

    }

    fun sifreDegisti(yeniSifre: String) {
        _sifre.value = yeniSifre
        formuDogrula()
    }

    fun girisYap() {
        if (!_isFormValid.value) return
        viewModelScope.launch {
            _bildirimOlayi.emit("✅ Giriş Başarılı.")

        }
    }

    fun formuDogrula() {
        val email = _email.value.trim()
        val sifre = _sifre.value

        val emailGecerlimi = email.contains("@") && email.contains(".")
        val sifreGecerlimi = sifre.length >= 6

        _emailHataMesaji.value = if (email.isNotEmpty() && !emailGecerlimi) {
            "E-posta alanı '@' ve '.' içermelidir."
        } else {
            ""
        }

        _sifreHataMesaji.value = if (sifre.isNotEmpty() && !sifreGecerlimi) {
            "Sifre en az 6 karakterden oluşmalıdır"
        } else {
            ""
        }

        _isFormValid.value = emailGecerlimi && sifreGecerlimi

    }


}