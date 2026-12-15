package br.com.controledespesaapp.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import br.com.controledespesaapp.ui.theme.ControleDespesaAppTheme

@Composable
fun FiltroTextField(
    textoFiltro: String = "",
    onFiltroChange: (String) -> Unit = {},
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = textoFiltro,
        onValueChange = { novoValor ->
            onFiltroChange(novoValor)
        },
        shape = RoundedCornerShape(50),
        modifier = modifier.fillMaxWidth(),
        singleLine = true,
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = null
            )
        },
        label = {
            Text(text = "Filtrar despesas")
        },
        placeholder = {
            Text(text = "Digite descrição ou categoria...")
        }
    )
}

@Preview(showBackground = true)
@Composable
private fun FiltroTextFieldPreview() {
    ControleDespesaAppTheme {
        FiltroTextField()
    }
}
