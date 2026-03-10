data class Produto(
    var nome: String,
    var preco: Double,
    var estoque: Int
) {

    fun vender(quantidade: Int) {
        if (quantidade <= estoque) {
            estoque -= quantidade
            println("Venda realizada: $quantidade unidades de $nome")
        } else {
            println("Estoque insuficiente de $nome")
        }
    }

    fun repor(quantidade: Int) {
        estoque += quantidade
        println("Reposição realizada: $quantidade unidades de $nome")
    }

    fun exibirInfo() {
        println("Produto: $nome")
        println("Preço: R$ $preco")
        println("Estoque: $estoque")
        println("----------------------")
    }
}

fun main() {

    val p1 = Produto("Mouse", 50.0, 10)
    val p2 = Produto("Teclado", 120.0, 5)
    val p3 = Produto("Monitor", 900.0, 3)
    val p4 = Produto("Notebook", 3500.0, 2)
    val p5 = Produto("Headset", 200.0, 8)

    val listaProdutos = listOf(p1, p2, p3, p4, p5)

    for (produto in listaProdutos) {
        produto.exibirInfo()
    }
	
    //Testes dos métodos
    p1.vender(3)
    p2.vender(10) // Sem estoque
    p3.repor(5)

    println("\nApós operações:\n")

    for (produto in listaProdutos) {
        produto.exibirInfo()
    }
}