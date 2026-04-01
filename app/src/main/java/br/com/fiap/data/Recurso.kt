package br.com.fiap.data

import java.time.LocalDate

data class Recurso(
    val id: Int,
    val nomeDoRecurso: String,
    val categoria: CategoriaRecurso,
    var disponivel: Boolean = true,
    val valorEstimado: Double,
    val historico: MutableList<String> = mutableListOf()
) {

    fun podeSerAlocado(): Boolean {
        return disponivel && valorEstimado <= 5000.0
    }

    fun registrarMovimentacao(descricao: String) {
        historico.add("[Hoje] $descricao")
    }

    fun calcularDepreciacaoMensal(vidaUtilMeses: Int = 36): Double {
        return valorEstimado / vidaUtilMeses
    }

    override fun toString(): String {
        return "Recurso(id=$id, nome='$nomeDoRecurso', categoria=$categoria, " +
                "disponivel=$disponivel, valor=R$${"%.2f".format(valorEstimado)})"
    }
}