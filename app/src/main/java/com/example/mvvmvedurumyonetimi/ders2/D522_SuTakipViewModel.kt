package com.example.mvvmvedurumyonetimi.ders2

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class D522_SuTakipViewModel : ViewModel() {
    val gunlukhedef = 8
    private val _icilenBardak = MutableStateFlow(0)


    val icilenBardak: StateFlow<Int> = _icilenBardak.asStateFlow()

    fun bardakEkle() {
        if (_icilenBardak.value < gunlukhedef) {
            _icilenBardak.value++
        }

    }

    fun sifirla() {
        _icilenBardak.value = 0
    }

}