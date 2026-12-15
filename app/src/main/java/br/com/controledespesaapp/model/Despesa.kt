package br.com.controledespesaapp.model

data class Despesa(
    val descricao: String,
    val valor: Double,
    val categoria: String // "Alimentação", "Transporte" ou "Lazer"
)

// Dados de exemplo apenas para visualizar no @Preview da tela
val sampleDespesas = listOf(
    Despesa(descricao = "Almoço Executivo", valor = 35.00, categoria = "Alimentação"),
    Despesa(descricao = "Corrida de Uber", valor = 18.50, categoria = "Transporte"),
    Despesa(descricao = "Ingresso Cinema", valor = 40.00, categoria = "Lazer"),
    Despesa(descricao = "Lanche da Tarde", valor = 15.00, categoria = "Alimentação")
)
