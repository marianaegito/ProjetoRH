package br.com.fiap.data

data class Colaborador(
    val id: Int,
    val nome: String,
    val cargo: String,
    val salario: Double,
    val dataDeAdmissao: String,
    val ativo: Boolean = true
)