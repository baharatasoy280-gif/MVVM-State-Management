package com.example.mvvmvedurumyonetimi.ders6

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.ViewModelInitializer
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class HavaDurumuViewModel : ViewModel() {
    private val _uiState = MutableStateFlow<HavaUIState>(HavaUIState.Yukleniyor)
    val uiState: StateFlow<HavaUIState> = _uiState.asStateFlow()


    fun yukleniyorYap() {
        _uiState.value = HavaUIState.Yukleniyor
    }

    fun HavaDurumunuGetir() {
        val rastgeleDerece = (18..32).random()
        _uiState.value = HavaUIState.Basarili(
            derece = rastgeleDerece,
            durum = "Güneşli🌞"
        )
    }

    fun hataOlustur() {
        _uiState.value = HavaUIState.Hata(
            mesaj = "İnternet bağlantısı kurulamadı!"
        )
    }

}