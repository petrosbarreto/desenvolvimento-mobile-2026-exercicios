package com.example.trabalho_para_amanha

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Cores possiveis
    private val cores = listOf(
        Color.parseColor("#E3F2FD"), // azul
        Color.parseColor("#E8F5E9"), // verde
        Color.parseColor("#FFF3E0"), // laranja
        Color.parseColor("#F3E5F5")  // roxo
    )

    // Cor
    private var indiceCor = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Pega os componentes pela ID do XML
        val rootLayout = findViewById<LinearLayout>(R.id.rootLayout)
        val btnMudarCor = findViewById<Button>(R.id.btnMudarCor)

        // Apenas a cor inicial
        rootLayout.setBackgroundColor(cores[indiceCor])

        // Trocar cor
        btnMudarCor.setOnClickListener {
            indiceCor = (indiceCor + 1) % cores.size
            rootLayout.setBackgroundColor(cores[indiceCor])
        }
    }
}
