package com.example.mvvmvedurumyonetimi.ders1

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class SayacViewModel : ViewModel() {
    var sayac by mutableStateOf(0)
        private set

    fun sayacArtir() {
        sayac++
    }

    fun sayacSifirla() {
        sayac = 0
    }
}