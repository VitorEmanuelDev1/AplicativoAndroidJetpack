
package br.com.controledespesaapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.controledespesaapp.dao.DespesaDao
import br.com.controledespesaapp.model.Despesa
import br.com.controledespesaapp.ui.screen.DespesaScreenUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class DespesaViewModel : ViewModel() {

    private val dao = DespesaDao()

    private val _uiState = MutableStateFlow(
        DespesaScreenUiState()
    )

    val uiState = _uiState.asStateFlow()

    private var todasDespesas: List<Despesa> = emptyList()

    init {
        viewModelScope.launch {
            dao.despesas().collect { despesas ->

                todasDespesas = despesas

                atualizarLista()
            }
        }
    }

    fun atualizarFiltro(novoFiltro: String) {

        _uiState.update {
            it.copy(filtro = novoFiltro)
        }

        atualizarLista()
    }

    private fun atualizarLista() {

        val filtroAtual = _uiState.value.filtro

        val despesasFiltradas = if (filtroAtual.isBlank()) {
            todasDespesas
        } else {
            todasDespesas.filter { despesa ->

                despesa.descricao.contains(
                    filtroAtual,
                    ignoreCase = true
                ) || despesa.categoria.contains(
                    filtroAtual,
                    ignoreCase = true
                )
            }
        }

        _uiState.update {
            it.copy(
                despesas = despesasFiltradas,
                totalGasto = todasDespesas.sumOf { despesa ->
                    despesa.valor
                },
                quantidadeItens = todasDespesas.size
            )
        }
    }

    fun removerDespesa(despesa: Despesa) {
        dao.remover(despesa)
    }
}
