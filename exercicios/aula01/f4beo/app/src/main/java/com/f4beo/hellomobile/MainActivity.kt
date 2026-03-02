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

        val btnMudarCor: Button = findViewById(R.id.btnMudarCor)

        val bgColors = arrayOf(
            Color.parseColor("#FABD2F"),
            Color.parseColor("#B8BB26"),
            Color.parseColor("#83A598"),
            Color.parseColor("#D3869B"),
            Color.parseColor("#8EC07C"),
        )

        var i = 0

        btnMudarCor.setOnClickListener {
            i = (i+1) % bgColors.size
            findViewById<LinearLayout>(R.id.rootLayout).setBackgroundColor(bgColors[i])
        }
    }
}