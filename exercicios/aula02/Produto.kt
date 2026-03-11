class Produto(var nome: String, var preco: Double, var estoque: Int){    
    	val estoqueProdutoInit:Int = estoque
       
    
	    fun exibirInfo(){
            println("Produto: nome - $nome | preco - $preco | estoque - $estoque")
        }
        
        fun vender(qtd: Int = 1){
            println("- Iniciando Venda -")
            
            if(qtd < 1){
                println("Valor inválido")
                return
            }
            
            if(estoque >= qtd){
                estoque -= qtd
            	println("$nome - $qtd vendido(s)")
            }else{
                println("Estoque insuficiente")
            }
            
        }
        
        fun repor(qtdRepor: Int = estoqueProdutoInit){
            println("- Iniciando Reposicao -")
            if(qtdRepor < 1){
                println("Valor Inválido")
                return
            }
            estoque += qtdRepor
            println("$nome - $qtdRepor adicionado(s) ao estoque")
            
        }
}


fun main() {
    val produto1 = Produto("Celular", 650.0, 10)
    val produto2 = Produto("Notebook", 1000.0, 10)
    val produto3 = Produto("Projetor", 350.0, 10)
    val produto4 = Produto("Tomada", 10.0, 10)
    val produto5 = Produto("Mouse", 20.0, 10)
    
    val produtos = listOf(produto1, produto2, produto3, produto4, produto5)  
    

    produtos[0].exibirInfo()
    produtos[0].vender(5)
    
    produtos[0].exibirInfo()
    produtos[0].repor(20)
    produtos[0].exibirInfo()

}