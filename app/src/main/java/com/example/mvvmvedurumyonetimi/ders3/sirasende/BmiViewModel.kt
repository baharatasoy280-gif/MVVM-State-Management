package com.example.mvvmvedurumyonetimi.ders3.sirasende

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class BmiViewModel : ViewModel() {
    var _kilo = MutableStateFlow("")
    val  kilo : StateFlow<String> = _kilo.asStateFlow()

    var _boy = MutableStateFlow("")
    val boy : StateFlow<String> =_boy.asStateFlow()
    var _durumMesaji = MutableStateFlow("-")
    val durumMesaji : StateFlow<String> =_durumMesaji.asStateFlow()

    fun bmiSonucuHesapla(){
        val boy = _boy.value.toDoubleOrNull()
        val kilo = _boy.value.toDoubleOrNull()



    }


}