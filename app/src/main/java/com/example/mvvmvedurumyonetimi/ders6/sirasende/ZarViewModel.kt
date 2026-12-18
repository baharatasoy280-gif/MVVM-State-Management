package com.example.mvvmvedurumyonetimi.ders6.sirasende

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ZarViewModel : ViewModel() {


    private val _ZarUI = MutableStateFlow<ZarUiState>(ZarUiState.Yukleniyor)
    val zarUI: StateFlow<ZarUiState> = _ZarUI.asStateFlow()

    fun zariSalla() {
        _ZarUI.value = ZarUiState.Yukleniyor


    }

    fun zariAt() {
        var sonuc = (1..7).random()
        if (sonuc == 7) {
            _ZarUI.value = ZarUiState.Hata("Zar masadan düştü!!")
        } else {
            _ZarUI.value = ZarUiState.Basarili(sonuc)
        }

    }


}