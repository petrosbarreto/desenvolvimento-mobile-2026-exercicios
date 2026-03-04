package com.rafaelsouza.hellomobile

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Array de cores para o Background
        val cores = arrayOf(
            Color.parseColor("#B2F2BB"), //Verde
            Color.parseColor("#FFF9C4"), //Amarelo
            Color.parseColor("#AEC6CF"), //Azul Bebê
            Color.parseColor("#F4C2C2"), //Rosa
            Color.parseColor("#E6E6FA"), //Lavanda
            Color.parseColor("#FFDAB9")  //Pêssego
        )

        // Referências
        val rootLayout: LinearLayout = findViewById(R.id.rootLayout)
        val btnMudarCor: Button = findViewById(R.id.btnMudarCor)


        var contador = 0

        // Função para mudar a cor do background
        btnMudarCor.setOnClickListener {
            contador = (contador + 1) % cores.size
            rootLayout.setBackgroundColor(cores[contador])
        }
    }
}