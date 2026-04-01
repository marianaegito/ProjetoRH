package br.com.fiap.data

import java.time.LocalDate

data class Alocacao(
    val colaboradorId: Int,
    val recursoId: Int,
    val data: String = "Hoje",
    val observacao: String = ""
) {
    override fun toString(): String {
        return "Alocacao(colaboradorId=$colaboradorId, recursoId=$recursoId, " +
                "data=$data, obs='$observacao')"
    }
}
