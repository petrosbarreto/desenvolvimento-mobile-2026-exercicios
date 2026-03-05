package com.viniciusandrade.hellomobile

import android.content.Context
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.core.graphics.toColorInt
import androidx.core.content.edit

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Definindo a instancia do shared preferences
        val sharedPref = getPreferences(Context.MODE_PRIVATE)

        // Array de cores
        val cores = arrayOf(
            "#FFFFFF".toColorInt(), // Branco
            "#E3F2FD".toColorInt(), // Azul claro
            "#FFF9C4".toColorInt(), // Amarelo claro
            "#E8EAED".toColorInt(), // Cinza Frio
            "#F4EFEB".toColorInt(), // Greige
            "#E4E6E1".toColorInt()  // Sálvia
        )

        //  Recuperar o último índice salvo
        var indice = sharedPref.getInt("indice", 0)

        // Referências dos componentes
        val rootLayout: LinearLayout = findViewById(R.id.rootLayout)
        val btnMudarCor: Button = findViewById(R.id.btnMudarCor)
        val btnReset: Button = findViewById(R.id.btnReset)

        // Aplicar a cor inicial
        rootLayout.setBackgroundColor(cores[indice])

        // Lógica para mudar a cor
        btnMudarCor.setOnClickListener {
            indice = (indice + 1) % cores.size
            rootLayout.setBackgroundColor(cores[indice])

            // Salvar no SharedPreferences
            sharedPref.edit {
                putInt("indice", indice)
            }
        }

        // Lógica para resetar
        btnReset.setOnClickListener {
            indice = 0
            rootLayout.setBackgroundColor(cores[0])
            sharedPref.edit {
                putInt("indice", 0)
            }
        }
    }
}