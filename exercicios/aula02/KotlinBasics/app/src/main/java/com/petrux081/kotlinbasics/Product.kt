package com.petrux081.kotlinbasics

class Product(val nome: String, val preco: Double, var estoque: Int) {
    fun vender() {
        if (estoque >= 1) {
            estoque--
        }
    }

    fun repor(){
        estoque++
    }

    fun exibirInfo(){
        println("Nome do produto: $nome, Valor: $preco, Quantidade em estoque: $estoque")

    }


}
fun main(){
    val p1 = Product("Leite", 7.50, 20)
    val p2 = Product("Oléo", 10.0, 40)
    val p3 = Product("Ovos", 15.0, 30)
    val p4 = Product("Refri", 8.50, 0)
    val p5 = Product("Suco", 12.50, 20)

    p1.exibirInfo()
    p1.vender()
    p1.exibirInfo()

    p2.exibirInfo()
    p2.repor()
    p2.exibirInfo()

    p3.exibirInfo()
    p3.vender()
    p3.vender()
    p3.vender()
    p3.vender()
    p3.vender()
    p3.vender()
    p3.exibirInfo()

    p4.exibirInfo()
    p4.vender()
    p4.exibirInfo()

}