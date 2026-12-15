
package br.com.controledespesaapp.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.controledespesaapp.model.Despesa
import br.com.controledespesaapp.ui.components.DespesaItemCard
import br.com.controledespesaapp.ui.components.FiltroTextField
import br.com.controledespesaapp.ui.components.ResumoDespesasCard
import br.com.controledespesaapp.ui.theme.ControleDespesaAppTheme
import br.com.controledespesaapp.ui.viewmodel.DespesaViewModel

data class DespesaScreenUiState(
    val despesas: List<Despesa> = emptyList(),
    val filtro: String = "",
    val totalGasto: Double = 0.0,
    val quantidadeItens: Int = 0
)

@Composable
fun DespesaScreen(
    viewModel: DespesaViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()

    DespesaScreenContent(
        uiState = uiState,
        onFiltroChange = viewModel::atualizarFiltro,
        onRemoverClick = viewModel::removerDespesa,
        modifier = modifier
    )
}

@Composable
private fun DespesaScreenContent(
    uiState: DespesaScreenUiState,
    onFiltroChange: (String) -> Unit,
    onRemoverClick: (Despesa) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        // 1. Resumo das despesas
        ResumoDespesasCard(
            totalGasto = uiState.totalGasto,
            quantidadeItens = uiState.quantidadeItens,
            modifier = Modifier.padding(top = 16.dp)
        )

        // 2. Campo de filtro
        FiltroTextField(
            textoFiltro = uiState.filtro,
            onFiltroChange = onFiltroChange
        )

        Text(
            text = "Minhas Despesas",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        // 3. Lista de despesas
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(bottom = 80.dp)
        ) {
            items(uiState.despesas) { despesa ->
                DespesaItemCard(
                    despesa = despesa,
                    onRemoverClick = {
                        onRemoverClick(despesa)
                    }
                )
            }
        }
    }
}

// Preview da tela
@Preview(showBackground = true)
@Composable
private fun DespesaScreenPreview() {
    ControleDespesaAppTheme {
        DespesaScreenContent(
            uiState = DespesaScreenUiState(),
            onFiltroChange = {},
            onRemoverClick = {}
        )
    }
}
