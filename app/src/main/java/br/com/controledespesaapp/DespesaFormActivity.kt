
package br.com.controledespesaapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import br.com.controledespesaapp.ui.screen.DespesaFormScreen
import br.com.controledespesaapp.ui.theme.ControleDespesaAppTheme
import br.com.controledespesaapp.ui.viewmodel.DespesaFormViewModel

class DespesaFormActivity : ComponentActivity() {

    private val viewModel: DespesaFormViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ControleDespesaAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    DespesaFormScreen(
                        viewModel = viewModel,
                        onNavigateBack = {
                            finish()
                        },
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
