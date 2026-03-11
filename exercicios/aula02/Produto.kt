class Produto(val nome: String, val preco: Double, private var estoque: Int) {

    fun vender(quantidade: Int): Boolean {
         
        return if(quantidade <= estoque) {
            estoque -= quantidade
            true
        } else {
            false
        }       
    }

    fun repor(quantidade: Int) {
        if (quantidade > 0) {
            estoque += quantidade
        }
    }

    fun exibirInfo() {
        val titulo = "Produto: ${nome}"
        val linha = "=".repeat(titulo.length)

        val informacoes = """
        $linha
        $titulo
        Preço: ${preco}
        Estoque: ${estoque}
        $linha
        """.trimIndent()
        println(informacoes)
    }

}

fun main(){
    
    val produtos = listOf(
        Produto("Leite Itambé", 10.5, 20),
        Produto("Pão Francês", 5.0, 50),
        Produto("Arroz", 25.0, 30),
        Produto("Feijão Carioca", 8.5, 40),
        Produto("Café Petinho", 15.0, 10)
    )

    for (produto in produtos) {
        produto.exibirInfo()
        produto.vender(20)
        produto.exibirInfo()
        produto.repor(10)
        produto.exibirInfo()   
    }


}