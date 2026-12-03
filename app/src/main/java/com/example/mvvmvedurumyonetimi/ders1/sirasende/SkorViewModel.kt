package com.example.mvvmvedurumyonetimi.ders1.sirasende

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class SkorViewModel : ViewModel(){

    var evSahibiSkor by mutableStateOf(0)
        private set

    var departmanSkor by mutableStateOf(0)
        private set

    fun skorlariSifirla(){
        evSahibiSkor = 0
        departmanSkor =0
    }




}