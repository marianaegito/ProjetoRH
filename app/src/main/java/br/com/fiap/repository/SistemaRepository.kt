package br.com.fiap.repository

import br.com.fiap.data.*

class SistemaRepository {

    private val colaboradores = mutableListOf<Colaborador>()
    private val recursos = mutableListOf<Recurso>()
    private val alocacoes = mutableListOf<Alocacao>()

    fun adicionarColaborador(colab: Colaborador) {
        colaboradores.add(colab)
    }

    fun adicionarRecurso(recurso: Recurso) {
        recursos.add(recurso)
    }

    fun alocarRecurso(alocacao: Alocacao): Boolean {

        val recurso = recursos.find { it.id == alocacao.recursoId }

        return if (recurso != null && recurso.disponivel) {
            recurso.disponivel = false
            alocacoes.add(alocacao)
            true
        } else {
            false
        }
    }
}