package br.com.fiap.data

data class Alocacao(
    val colaboradorId: Int,
    val recursoId: Int,
    val data: String,
    val observacao: String
)