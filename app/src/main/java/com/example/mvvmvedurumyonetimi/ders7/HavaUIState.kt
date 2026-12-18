package com.example.mvvmvedurumyonetimi.ders7

sealed interface HavaUIState {

    object Baslangic: HavaUIState

    object Yukleniyor : HavaUIState
    data class Basarili(
        val derece: Int,
        val durum: String
    ) : HavaUIState

    data class Hata(val mesaj: String) : HavaUIState



}