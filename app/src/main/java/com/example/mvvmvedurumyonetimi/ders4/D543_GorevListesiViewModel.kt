package com.example.mvvmvedurumyonetimi.ders4

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class D543_GorevListesiViewModel : ViewModel() {

    private val _yeniGorevMetni = MutableStateFlow("")
    val yeniGorevMetni: StateFlow<String> = _yeniGorevMetni.asStateFlow()


    private val _gorevler = MutableStateFlow<List<String>>(emptyList())

    val gorevler: StateFlow<List<String>> = _gorevler.asStateFlow()

    fun metinDegisti(yeniMetin: String) {
        _yeniGorevMetni.value = yeniMetin

    }

    fun gorevEkle() {
        val metin = _yeniGorevMetni.value.trim()
        if (metin.isBlank()) return

        val guncelListe = _gorevler.value.toMutableList()
        guncelListe.add(metin)
        _gorevler.value = guncelListe

        _yeniGorevMetni.value = ""
    }

    fun gorevSil(silinecekGorev: String) {
        val guncelListe = _gorevler.value.toMutableList()
        guncelListe.remove(silinecekGorev)
        _gorevler.value = guncelListe
    }


}