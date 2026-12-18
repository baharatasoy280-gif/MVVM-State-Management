package com.example.mvvmvedurumyonetimi.ders7

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


class HavaDurumuViewModel : ViewModel() {
    private val _uiState = MutableStateFlow<HavaUIState>(HavaUIState.Baslangic)
    val uiState: StateFlow<HavaUIState> = _uiState.asStateFlow()

    fun havaDurumunuGetir() {
        //Zaten Hava Durumunu Sorgula butonuna basıldıysa ve yükleniyor moduna geçildiyese,
        //üst üste tıklamalarda yeni corotuine oluşturulmasını engelle
        if (_uiState.value == HavaUIState.Yukleniyor) return

        viewModelScope.launch {
            //1.ekranı yükleniyor moduna geçir
            _uiState.value = HavaUIState.Yukleniyor
            //2.API sorgusu yapıyormuş gibi, 3 saniyelik sahte bir bekleme işlemi yapalım
            delay(3000)
            //3.süre dolduğunda ekranda başarılı veya hata sonucunu göster
            val sans = (1..4).random()
            if (sans == 4) {
                _uiState.value =
                    HavaUIState.Hata("Sunucuya ulaşılamadı.Lütfen daha sonra tekrar deneyiniz.")
            } else {
                val rastgeleDerece = (18..34).random()
                _uiState.value = HavaUIState.Basarili(rastgeleDerece, "Güneşli🌞")
            }


        }
    }


}