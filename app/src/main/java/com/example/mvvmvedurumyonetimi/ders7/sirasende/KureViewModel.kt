package com.example.mvvmvedurumyonetimi.ders7.sirasende

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class KureViewModel : ViewModel() {
    private val cevaplar = listOf(
        "Kesinlikle evet! ✨",
        "Büyük ihtimalle evet 👍",
        "Şu an belirsiz, tekrar sor 🤔",
        "Pek sanmıyorum 😅",
        "Kesinlikle hayır ❌"

    )
    private val _uiState = MutableStateFlow<KureUiState>(KureUiState.Baslangic)
    val uiState: StateFlow<KureUiState> = _uiState.asStateFlow()

    private val _soruMetni = MutableStateFlow("")
    val soruMetni: StateFlow<String> = _soruMetni.asStateFlow()

    fun kureyeSor() {
        if (_uiState.value == KureUiState.Dusunuyor) return
        if (_soruMetni.value.isBlank()) {
            _uiState.value = KureUiState.Hata("Önce aklındaki soruyu yazmalısın")
        }

        viewModelScope.launch {
            _uiState.value = KureUiState.Dusunuyor

            delay(2000)
            val rastgeleCevap = cevaplar.random()
            _uiState.value = KureUiState.Cevap(rastgeleCevap)


        }

    }

    fun soruDegisti(yeniMetin: String){
        _soruMetni.value =yeniMetin
    }


}