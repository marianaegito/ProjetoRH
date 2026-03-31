package br.com.fiap

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.State
import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {

    private val _texto = mutableStateOf("Olá ViewModel")

    val texto: State<String> = _texto
}