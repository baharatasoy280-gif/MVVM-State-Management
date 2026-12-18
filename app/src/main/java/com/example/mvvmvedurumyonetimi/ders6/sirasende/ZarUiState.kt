package com.example.mvvmvedurumyonetimi.ders6.sirasende

sealed interface ZarUiState {

    object Yukleniyor : ZarUiState


    data class Basarili(
        val zarDegeri : Int,

    ): ZarUiState

    data class Hata(
        val mesaj: String
    ): ZarUiState


}