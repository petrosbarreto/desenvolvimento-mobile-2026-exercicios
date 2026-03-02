package com.f4beo.hellomobile

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity
import android.widget.LinearLayout
import androidx.core.graphics.toColorInt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnMudarCor: Button = findViewById(R.id.btnMudarCor) //Acha o botão pelo id no layout

        val bgColors = arrayOf( // cria um array de cores
            Color.parseColor("#FABD2F"),
            Color.parseColor("#B8BB26"),
            Color.parseColor("#83A598"),
            Color.parseColor("#D3869B"),
            Color.parseColor("#8EC07C"),
        )

        var i = 0 // criando a variavel fora para não criar toda vez que clicar no botão

        btnMudarCor.setOnClickListener { //adicionando um linstener no botão que executa a ação abaixo ao detectar clique.
            i = (i+1) % bgColors.size //cicla a variavel i pelos indices do array ( A operação de módulo não permite ir além do tamanho máximo do array.)
            findViewById<LinearLayout>(R.id.rootLayout).setBackgroundColor(bgColors[i]) //procura o background do layout e seta a cor para o indice
        }
    }
}