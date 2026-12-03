package com.example.mvvmvedurumyonetimi.ders2.sirasende

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class KarakterSayaciViewModel : ViewModel() {

    private val _metin = MutableStateFlow("")

    val metin: StateFlow<String> = _metin.asStateFlow()
    val maksimumKarakter = 140

    fun metinGuncelle(yeniMetin: String) {
        _metin.value =yeniMetin
    }
    fun metniTemizle(){
        _metin.value =""
    }


}