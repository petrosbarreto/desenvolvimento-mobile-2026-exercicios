package com.projeto.calculadora

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val frente = findViewById<ConstraintLayout>(R.id.frente)
        val verso = findViewById<ConstraintLayout>(R.id.verso)
        val btnVirar = findViewById<Button>(R.id.btnVirar)

        btnVirar.setOnClickListener {
            if (frente.visibility == View.VISIBLE) {
                frente.visibility = View.GONE
                verso.visibility = View.VISIBLE
            } else {
                frente.visibility = View.VISIBLE
                verso.visibility = View.GONE
            }
        }
    }
}