package br.com.controledespesaapp.dao

import br.com.controledespesaapp.model.Despesa
import br.com.controledespesaapp.model.sampleDespesas
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class DespesaDao {

    companion object {
        private val _despesas = MutableStateFlow<List<Despesa>>(sampleDespesas)
    }

    fun despesas(): StateFlow<List<Despesa>> = _despesas.asStateFlow()

    fun salvar(despesa: Despesa) {
        _despesas.update { listaAtual ->
            listaAtual + despesa
        }
    }

    fun remover(despesa: Despesa) {
        _despesas.update { listaAtual ->
            listaAtual - despesa
        }
    }
}
