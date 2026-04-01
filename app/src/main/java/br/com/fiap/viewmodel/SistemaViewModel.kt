package br.com.fiap.viewmodel

import androidx.lifecycle.ViewModel
import br.com.fiap.data.*
import br.com.fiap.repository.SistemaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

// ================= UI STATE =================

data class ErsUiState(
    val colaboradores: List<Colaborador> = emptyList(),
    val recursos: List<Recurso> = emptyList(),
    val alocacoes: List<Alocacao> = emptyList(),
    val mensagem: String = "",
    val erro: Boolean = false,
    val telaAtual: Tela = Tela.HOME,
    val colaboradorSelecionadoId: Int? = null
)

// ================= TELAS =================

enum class Tela { HOME, COLABORADORES, RECURSOS, ALOCACOES, METRICAS }

// ================= VIEWMODEL =================

class SistemaViewModel : ViewModel() {

    private val repository = SistemaRepository()

    private val _uiState = MutableStateFlow(ErsUiState())
    val uiState: StateFlow<ErsUiState> = _uiState.asStateFlow()

    init {
        repository.popularDadosIniciais()
        recarregar()
    }

    // ================= NAVEGAÇÃO =================

    fun navegarPara(tela: Tela) {
        _uiState.value = _uiState.value.copy(
            telaAtual = tela,
            mensagem = ""
        )
    }

    // ================= RELOAD =================

    private fun recarregar() {
        _uiState.value = _uiState.value.copy(
            colaboradores = repository.listarColaboradores(),
            recursos = repository.listarRecursos(),
            alocacoes = repository.listarAlocacoes()
        )
    }

    // ================= MENSAGENS =================

    private fun sucesso(msg: String) {
        _uiState.value = _uiState.value.copy(
            mensagem = msg,
            erro = false
        )
        recarregar()
    }

    private fun falha(msg: String) {
        _uiState.value = _uiState.value.copy(
            mensagem = msg,
            erro = true
        )
    }

    // ================= COLABORADORES =================

    fun cadastrarColaborador(
        id: String,
        nome: String,
        cargo: String,
        salario: String
    ) {
        val idInt = id.toIntOrNull() ?: return falha("ID inválido")

        val sal = salario.replace(",", ".").toDoubleOrNull()
            ?: return falha("Salário inválido")

        repository.cadastrarColaborador(idInt, nome, cargo, sal)
            .onSuccess { sucesso("Colaborador '${it.nome}' cadastrado!") }
            .onFailure { falha(it.message ?: "Erro ao cadastrar") }
    }

    fun promoverColaborador(
        id: Int,
        novoCargo: String,
        novoSalario: String
    ) {
        val sal = novoSalario.replace(",", ".").toDoubleOrNull()
            ?: return falha("Salário inválido")

        repository.promoverColaborador(id, novoCargo, sal)
            .onSuccess { sucesso("${it.nome} promovido para $novoCargo") }
            .onFailure { falha(it.message ?: "Erro ao promover") }
    }

    fun desligarColaborador(id: Int) {
        repository.desligarColaborador(id)
            .onSuccess { sucesso("${it.nome} desligado") }
            .onFailure { falha(it.message ?: "Erro ao desligar") }
    }

    // ================= RECURSOS =================

    fun cadastrarRecurso(
        id: String,
        nome: String,
        categoria: CategoriaRecurso,
        valor: String
    ) {
        val idInt = id.toIntOrNull() ?: return falha("ID inválido")

        val v = valor.replace(",", ".").toDoubleOrNull()
            ?: return falha("Valor inválido")

        repository.cadastrarRecurso(idInt, nome, categoria, v)
            .onSuccess { sucesso("Recurso '${it.nomeDoRecurso}' cadastrado!") }
            .onFailure { falha(it.message ?: "Erro ao cadastrar recurso") }
    }

    // ================= ALOCAÇÕES =================

    fun alocarRecurso(colaboradorId: Int, recursoId: Int) {
        repository.alocarRecurso(colaboradorId, recursoId)
            .onSuccess { sucesso("Recurso alocado com sucesso!") }
            .onFailure { falha(it.message ?: "Erro ao alocar") }
    }

    fun devolverRecurso(colaboradorId: Int, recursoId: Int) {
        repository.devolverRecurso(colaboradorId, recursoId)
            .onSuccess { sucesso("Recurso devolvido com sucesso!") }
            .onFailure { falha(it.message ?: "Erro ao devolver") }
    }

    // ================= MÉTRICAS =================

    fun custoColaborador(id: Int): Double =
        repository.custoTotalPorColaborador(id)

    fun valorInventario(): Double =
        repository.valorTotalInventario()

    fun alertasCriticos(): List<Recurso> =
        repository.alertasRecursosCriticos()

    fun depreciacao(): List<Pair<Recurso, Double>> =
        repository.relatorioDepreciacao()

    fun alocacoesDe(colaboradorId: Int): List<Alocacao> =
        repository.alocacoesPorColaborador(colaboradorId)

    // ================= AUX =================

    fun selecionarColaborador(id: Int?) {
        _uiState.value = _uiState.value.copy(
            colaboradorSelecionadoId = id
        )
    }

    fun limparMensagem() {
        _uiState.value = _uiState.value.copy(
            mensagem = ""
        )
    }
}