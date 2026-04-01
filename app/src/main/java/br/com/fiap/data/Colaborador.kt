package br.com.fiap.data

import java.time.LocalDate

data class Colaborador(
    val id: Int,
    var nome: String,
    var cargo: String,
    var salario: Double,
    val dataDeAdmissao: String = "Hoje",
    var ativo: Boolean = true
) {

    fun promover(novoCargo: String, novoSalario: Double) {
        cargo = novoCargo
        salario = novoSalario
    }

    fun desligar() {
        ativo = false
    }

    override fun toString(): String {
        return "Colaborador(id=$id, nome='$nome', cargo='$cargo', " +
                "salario=R$${"%.2f".format(salario)}, ativo=$ativo, " +
                "admissao=$dataDeAdmissao)"
    }
}