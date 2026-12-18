package com.example.mvvmvedurumyonetimi.ders7.sirasende

sealed interface KureUiState {

    object Baslangic : KureUiState

    object Dusunuyor : KureUiState

    data class Cevap(
        val metin: String
    ): KureUiState

    data class Hata(
        val mesaj: String
    ): KureUiState


}