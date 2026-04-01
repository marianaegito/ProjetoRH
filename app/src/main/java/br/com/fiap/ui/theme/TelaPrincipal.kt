package br.com.fiap.ui.theme

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import br.com.fiap.viewmodel.*

/* ================= CORES ================= */

private val Azul = Color(0xFF1565C0)
private val Cinza = Color(0xFFF5F7FA)
private val Branco = Color(0xFFFFFFFF)

/* ================= ENTRY POINT ================= */

@Composable
fun TelaPrincipal(vm: SistemaViewModel = viewModel()) {

    val state by vm.uiState.collectAsState()

    Scaffold(
        bottomBar = {
            BottomNavBar(state.telaAtual) { vm.navegarPara(it) }
        },
        containerColor = Cinza
    ) { padding ->

        Column(Modifier.padding(padding)) {

            TopHeader(state.telaAtual)

            AnimatedContent(
                targetState = state.telaAtual,
                transitionSpec = { fadeIn() togetherWith fadeOut() }
            ) { tela ->

                when (tela) {
                    Tela.HOME -> TelaHome(state)
                    Tela.COLABORADORES -> TelaSimples("Colaboradores")
                    Tela.RECURSOS -> TelaSimples("Recursos")
                    Tela.ALOCACOES -> TelaSimples("Alocações")
                    Tela.METRICAS -> TelaSimples("Métricas")
                }
            }
        }
    }
}

/* ================= HEADER ================= */

@Composable
fun TopHeader(tela: Tela) {

    val titulo = when (tela) {
        Tela.HOME -> "Home"
        Tela.COLABORADORES -> "Colaboradores"
        Tela.RECURSOS -> "Recursos"
        Tela.ALOCACOES -> "Alocações"
        Tela.METRICAS -> "Métricas"
    }

    Box(
        Modifier
            .fillMaxWidth()
            .background(Azul)
            .padding(16.dp)
    ) {
        Text(
            text = titulo,
            color = Branco,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

/* ================= BOTTOM NAV ================= */

@Composable
fun BottomNavBar(atual: Tela, onSelect: (Tela) -> Unit) {

    NavigationBar(containerColor = Branco) {

        val items = listOf(
            Tela.HOME to Icons.Default.Home,
            Tela.COLABORADORES to Icons.Default.Person,
            Tela.RECURSOS to Icons.Default.Build,
            Tela.ALOCACOES to Icons.Default.Refresh,   // 🔥 SUBSTITUI Sync
            Tela.METRICAS to Icons.Default.Info        // 🔥 SUBSTITUI BarChart
        )

        items.forEach { (tela, icon) ->

            NavigationBarItem(
                selected = atual == tela,
                onClick = { onSelect(tela) },
                icon = { Icon(icon, contentDescription = null) },
                label = { Text(tela.name) }
            )
        }
    }
}

/* ================= HOME ================= */

@Composable
fun TelaHome(state: ErsUiState) {

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(
            "Sistema corporativo funcionando 🚀",
            fontWeight = FontWeight.Bold
        )

        Text("Colaboradores ativos: ${state.colaboradores.count { it.ativo }}")
        Text("Recursos disponíveis: ${state.recursos.count { it.disponivel }}")
        Text("Alocações: ${state.alocacoes.size}")
    }
}

/* ================= TELA SIMPLES ================= */

@Composable
fun TelaSimples(nome: String) {
    Box(
        Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = nome, fontSize = 20.sp)
    }
}