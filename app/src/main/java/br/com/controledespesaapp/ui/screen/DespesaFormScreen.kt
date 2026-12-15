
package br.com.controledespesaapp.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.controledespesaapp.ui.theme.ControleDespesaAppTheme
import br.com.controledespesaapp.ui.viewmodel.DespesaFormViewModel

// Estado do formulário
data class DespesaFormScreenUiState(
    val descricao: String = "",
    val valor: String = "",
    val categoria: String = "",
    val erro: String = ""
)

// Tela conectada ao ViewModel
@Composable
fun DespesaFormScreen(
    viewModel: DespesaFormViewModel,
    onNavigateBack: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()

    DespesaFormContent(
        uiState = uiState,
        onDescricaoChange = viewModel::atualizarDescricao,
        onValorChange = viewModel::atualizarValor,
        onCategoriaChange = viewModel::atualizarCategoria,
        onSalvar = {
            if (viewModel.salvar()) {
                onNavigateBack()
            }
        },
        modifier = modifier
    )
}

// Conteúdo visual do formulário
@Composable
private fun DespesaFormContent(
    uiState: DespesaFormScreenUiState,
    onDescricaoChange: (String) -> Unit,
    onValorChange: (String) -> Unit,
    onCategoriaChange: (String) -> Unit,
    onSalvar: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Cadastrar Nova Despesa",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        // Campo de descrição
        OutlinedTextField(
            value = uiState.descricao,
            onValueChange = onDescricaoChange,
            label = { Text("Descrição (ex: Almoço, Uber)") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Next,
                capitalization = KeyboardCapitalization.Sentences
            )
        )

        // Campo de valor
        OutlinedTextField(
            value = uiState.valor,
            onValueChange = onValorChange,
            label = { Text("Valor (R$)") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal,
                imeAction = ImeAction.Next
            )
        )

        // Campo de categoria
        OutlinedTextField(
            value = uiState.categoria,
            onValueChange = onCategoriaChange,
            label = {
                Text("Categoria (ex: Alimentação, Transporte, Lazer)")
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Done,
                capitalization = KeyboardCapitalization.Words
            )
        )

        // Mensagem de validação, quando houver erro
        if (uiState.erro.isNotEmpty()) {
            Text(
                text = uiState.erro,
                color = androidx.compose.material3.MaterialTheme.colorScheme.error
            )
        }

        // Botão para salvar
        Button(
            onClick = onSalvar,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text(text = "Adicionar Despesa")
        }
    }
}

// Preview da tela
@Preview(showBackground = true)
@Composable
private fun DespesaFormScreenPreview() {
    ControleDespesaAppTheme {
        DespesaFormContent(
            uiState = DespesaFormScreenUiState(),
            onDescricaoChange = {},
            onValorChange = {},
            onCategoriaChange = {},
            onSalvar = {}
        )
    }
}
