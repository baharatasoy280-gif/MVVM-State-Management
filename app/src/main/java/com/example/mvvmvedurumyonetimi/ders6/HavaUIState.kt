package com.example.mvvmvedurumyonetimi.ders6

sealed interface HavaUIState {
    object Yukleniyor : HavaUIState

    data class Basarili(
        val derece: Int,
        val durum: String
    ) : HavaUIState

    data class Hata(val mesaj: String) : HavaUIState



}