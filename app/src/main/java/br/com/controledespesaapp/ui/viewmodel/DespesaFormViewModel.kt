package br.com.controledespesaapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import br.com.controledespesaapp.dao.DespesaDao
import br.com.controledespesaapp.model.Despesa
import br.com.controledespesaapp.ui.screen.DespesaFormScreenUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class DespesaFormViewModel : ViewModel() {

    private val dao = DespesaDao()

    private val _uiState = MutableStateFlow(DespesaFormScreenUiState())
    val uiState = _uiState.asStateFlow()

    fun atualizarDescricao(novaDescricao: String) {
        _uiState.update { it.copy(descricao = novaDescricao, erro = "") }
    }

    fun atualizarValor(novoValor: String) {
        _uiState.update { it.copy(valor = novoValor, erro = "") }
    }

    fun atualizarCategoria(novaCategoria: String) {
        _uiState.update { it.copy(categoria = novaCategoria, erro = "") }
    }


    fun salvar(): Boolean {
        val estadoAtual = _uiState.value
        val valorConvertido = estadoAtual.valor.replace(",", ".").toDoubleOrNull()

        if (estadoAtual.descricao.isBlank()) {
            _uiState.update { it.copy(erro = "Informe a descrição da despesa.") }
            return false
        }

        if (valorConvertido == null || valorConvertido <= 0.0) {
            _uiState.update { it.copy(erro = "Informe um valor maior que zero.") }
            return false
        }

        if (estadoAtual.categoria.isBlank()) {
            _uiState.update { it.copy(erro = "Informe a categoria da despesa.") }
            return false
        }

        val novaDespesa = Despesa(
            descricao = estadoAtual.descricao.trim(),
            valor = valorConvertido,
            categoria = estadoAtual.categoria.trim()
        )

        dao.salvar(novaDespesa)
        return true
    }
}
