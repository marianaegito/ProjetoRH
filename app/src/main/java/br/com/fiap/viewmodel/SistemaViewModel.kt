package br.com.fiap.viewmodel

import androidx.lifecycle.ViewModel
import br.com.fiap.repository.SistemaRepository
import br.com.fiap.data.*

class SistemaViewModel : ViewModel() {

    private val repository = SistemaRepository()

    fun testarSistema(): String {

        val colab = Colaborador(1, "João", "Dev", 5000.0, "01/01/2024")
        val recurso = Recurso(1, "Notebook", "TI", true, 3000.0)

        repository.adicionarColaborador(colab)
        repository.adicionarRecurso(recurso)

        val sucesso = repository.alocarRecurso(
            Alocacao(1, 1, "10/10/2025", "Projeto X")
        )

        return if (sucesso) {
            "Recurso alocado!"
        } else {
            "Recurso indisponível!"
        }
    }
}