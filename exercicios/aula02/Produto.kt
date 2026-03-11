package exercicios.aula02

class Produto(
    val nome: String,
    val preco: Double,
    var estoque: Int
) {
    fun vender(quantidade: Int) {
        if (quantidade <= 0) {
            println("❌ Quantidade inválida. A venda deve ser maior que zero.")
            return
        }

        if (quantidade <= estoque) {
            estoque -= quantidade
            println("✅ Venda de $quantidade un. de '$nome' realizada com sucesso! Estoque restante: $estoque")
        } else {
            println("⚠️ Estoque insuficiente para vender $quantidade un. de '$nome'. Estoque atual: $estoque")
        }
    }

    fun repor(quantidade: Int) {
        if (quantidade > 0) {
            estoque += quantidade
            println("📦 Reposição de $quantidade un. de '$nome' realizada. Novo estoque: $estoque")
        } else {
            println("❌ Quantidade inválida. A reposição deve ser maior que zero.")
        }
    }

    fun exibirInfo() {
        // formatando o preço para exibir com duas casas decimais
        val precoFormatado = String.format("%.2f", preco)
        println("📌 Produto: $nome | Preço: R$ $precoFormatado | Estoque: $estoque un.")
    }
}


fun main() {
    val produtos = listOf(
        Produto("notebook", 4500.00, 10),
        Produto("mouse sem fio", 150.50, 50),
        Produto("teclado mecanico", 350.00, 30),
        Produto("monitor 24 polegadas", 950.00, 15),
        Produto("cadeira ergonomica", 1200.00, 5)
    )

    println("--- INFORMAÇÕES INICIAIS ---")
    produtos.forEach { it.exibirInfo() }
    println()

    println("--- TESTANDO OPERAÇÕES ---")

    val notebook = produtos[0]
    val mouse = produtos[1]
    val cadeira = produtos[4]

    notebook.vender(2)

    cadeira.vender(10)

    cadeira.repor(10)

    cadeira.vender(10)

    mouse.repor(-5)
    mouse.vender(0)

    println()

    println("--- ESTADO FINAL APÓS OPERAÇÕES ---")
    notebook.exibirInfo()
    cadeira.exibirInfo()
    mouse.exibirInfo()
}