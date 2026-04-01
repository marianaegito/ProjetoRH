package br.com.fiap.repository

import br.com.fiap.data.*

class SistemaRepository {

    private val colaboradores = mutableListOf<Colaborador>()
    private val recursos = mutableListOf<Recurso>()
    private val alocacoes = mutableListOf<Alocacao>()

    // ================= COLABORADORES =================

    fun cadastrarColaborador(
        id: Int,
        nome: String,
        cargo: String,
        salario: Double,
        dataDeAdmissao: String = "Hoje"
    ): Result<Colaborador> {

        if (colaboradores.any { it.id == id }) {
            return Result.failure(Exception("Colaborador com id $id já existe"))
        }

        val col = Colaborador(
            id = id,
            nome = nome,
            cargo = cargo,
            salario = salario,
            dataDeAdmissao = dataDeAdmissao
        )

        colaboradores.add(col)
        return Result.success(col)
    }

    fun buscarColaborador(id: Int): Colaborador? =
        colaboradores.find { it.id == id }

    fun listarColaboradores(): List<Colaborador> =
        colaboradores.toList()

    fun promoverColaborador(id: Int, cargo: String, salario: Double): Result<Colaborador> {

        val col = buscarColaborador(id)
            ?: return Result.failure(Exception("Colaborador não encontrado"))

        if (!col.ativo) {
            return Result.failure(Exception("Colaborador inativo"))
        }

        col.promover(cargo, salario)
        return Result.success(col)
    }

    fun desligarColaborador(id: Int): Result<Colaborador> {

        val col = buscarColaborador(id)
            ?: return Result.failure(Exception("Colaborador não encontrado"))

        // devolve recursos
        alocacoes
            .filter { it.colaboradorId == id }
            .forEach { aloc ->
                recursos.find { it.id == aloc.recursoId }?.let { rec ->
                    rec.disponivel = true
                }
            }

        alocacoes.removeAll { it.colaboradorId == id }
        col.desligar()

        return Result.success(col)
    }

    // ================= RECURSOS =================

    fun cadastrarRecurso(
        id: Int,
        nome: String,
        categoria: CategoriaRecurso,
        valor: Double
    ): Result<Recurso> {

        if (recursos.any { it.id == id }) {
            return Result.failure(Exception("Recurso com id $id já existe"))
        }

        val rec = Recurso(
            id = id,
            nomeDoRecurso = nome,
            categoria = categoria,
            disponivel = true,
            valorEstimado = valor
        )

        recursos.add(rec)
        return Result.success(rec)
    }

    fun buscarRecurso(id: Int): Recurso? =
        recursos.find { it.id == id }

    fun listarRecursos(): List<Recurso> =
        recursos.toList()

    // ================= ALOCAÇÕES =================

    fun alocarRecurso(
        colaboradorId: Int,
        recursoId: Int,
        observacao: String = ""
    ): Result<Alocacao> {

        val col = buscarColaborador(colaboradorId)
            ?: return Result.failure(Exception("Colaborador não encontrado"))

        val rec = buscarRecurso(recursoId)
            ?: return Result.failure(Exception("Recurso não encontrado"))

        if (!col.ativo) {
            return Result.failure(Exception("Colaborador inativo"))
        }

        if (!rec.disponivel) {
            return Result.failure(Exception("Recurso já alocado"))
        }

        if (!rec.podeSerAlocado()) {
            return Result.failure(
                Exception("Recurso acima do limite precisa de autorização")
            )
        }

        rec.disponivel = false

        val aloc = Alocacao(
            colaboradorId = colaboradorId,
            recursoId = recursoId,
            data = "Hoje",
            observacao = observacao
        )

        alocacoes.add(aloc)
        return Result.success(aloc)
    }

    fun devolverRecurso(colaboradorId: Int, recursoId: Int): Result<Recurso> {

        val aloc = alocacoes.find {
            it.colaboradorId == colaboradorId && it.recursoId == recursoId
        } ?: return Result.failure(Exception("Alocação não encontrada"))

        val rec = buscarRecurso(recursoId)
            ?: return Result.failure(Exception("Recurso não encontrado"))

        rec.disponivel = true
        alocacoes.remove(aloc)

        return Result.success(rec)
    }

    fun listarAlocacoes(): List<Alocacao> =
        alocacoes.toList()

    fun alocacoesPorColaborador(id: Int): List<Alocacao> =
        alocacoes.filter { it.colaboradorId == id }

    // ================= MÉTRICAS =================

    fun custoTotalPorColaborador(id: Int): Double =
        alocacoesPorColaborador(id).sumOf { aloc ->
            recursos.find { it.id == aloc.recursoId }?.valorEstimado ?: 0.0
        }

    fun valorTotalInventario(): Double =
        recursos.sumOf { it.valorEstimado }

    fun alertasRecursosCriticos(): List<Recurso> =
        recursos.filter { it.valorEstimado > 5000 && !it.disponivel }

    fun relatorioDepreciacao(): List<Pair<Recurso, Double>> =
        recursos.map { it to it.calcularDepreciacaoMensal() }

    // ================= DADOS INICIAIS =================

    fun popularDadosIniciais() {

        cadastrarColaborador(1, "Ana Lima", "Analista RH", 4500.0)
        cadastrarColaborador(2, "Bruno Costa", "Dev Android", 7800.0)
        cadastrarColaborador(3, "Carla Souza", "Tech Lead", 12000.0)

        cadastrarRecurso(101, "Notebook", CategoriaRecurso.NOTEBOOK, 8999.99)
        cadastrarRecurso(102, "Monitor", CategoriaRecurso.MONITOR, 1899.0)
        cadastrarRecurso(103, "Celular", CategoriaRecurso.CELULAR, 5999.0)

        alocarRecurso(2, 101, "Onboarding")
        alocarRecurso(2, 102, "Setup estação")
        alocacoes.add(
            Alocacao(1, 103, "Hoje", "Uso corporativo")
        )
    }
}