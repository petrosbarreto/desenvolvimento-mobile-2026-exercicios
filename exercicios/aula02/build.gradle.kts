class Produto(
    val nome: String,
    var preco: Double,
    var estoque: Int
) {
    //vender (reduz o estoque)
    fun vender(qtd: Int) {
        if (qtd <= estoque) {
            estoque -= qtd
            println("Venda realizada: $qtd unidade(s) de $nome. Estoque restante: $estoque")
        } else {
            println("Estoque insuficiente para vender $qtd unidade(s) de $nome. Estoque atual: $estoque")
        }
    }

    // repor estoque (aumenta o estoque)
    fun repor(qtd: Int) {
        estoque += qtd
        println("Reposição realizada: $qtd unidade(s) de $nome. Novo estoque: $estoque")
    }

    //exibir informações do produto
    fun exibirInfo() {
        println("Produto: $nome")
        println("Preço: R$ %.2f".format(preco))
        println("Estoque: $estoque unidades")
        println("---")
    }
}

fun main() {
    //uma lista de produtos
    val produtos = mutableListOf(
        Produto("Notebook", 3500.0, 10),
        Produto("Mouse", 50.0, 25),
        Produto("Teclado", 120.0, 15)
    )

    //informações iniciais
    println("Estoque inicial")
    produtos.forEach { it.exibirInfo() }

    // chamando os métodos
    println("\nOperações")
    produtos[0].vender(3)        // Vende 3 notebooks
    produtos[1].vender(30)       // Tenta vender 30 mouses (estoque insuficiente)
    produtos[2].repor(5)         // Repõe 5 teclados

    // Exibindo as informações
    println("\nEstoque Final")
    produtos.forEach { it.exibirInfo() }
}