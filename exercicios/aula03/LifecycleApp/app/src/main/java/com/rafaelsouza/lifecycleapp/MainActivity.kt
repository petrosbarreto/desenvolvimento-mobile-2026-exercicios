package com.rafaelsouza.lifecycleapp

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    var onCreateCount = 0
    var onStartCount = 0
    var onResumeCount = 0
    var onPauseCount = 0
    var onStopCount = 0
    var onDestroyCount = 0

    private lateinit var tvCreate: TextView
    private lateinit var tvStart: TextView
    private lateinit var tvResume: TextView
    private lateinit var tvPause: TextView
    private lateinit var tvStop: TextView
    private lateinit var tvDestroy: TextView
    private lateinit var btnReset: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvCreate = findViewById(R.id.tvCreate)
        tvStart = findViewById(R.id.tvStart)
        tvResume = findViewById(R.id.tvResume)
        tvPause = findViewById(R.id.tvPause)
        tvStop = findViewById(R.id.tvStop)
        tvDestroy = findViewById(R.id.tvDestroy)
        btnReset = findViewById(R.id.btnReset)

        // Se os valores existirem ele restaura
        if (savedInstanceState != null) {
            onCreateCount = savedInstanceState.getInt("create")
            onStartCount = savedInstanceState.getInt("start")
            onResumeCount = savedInstanceState.getInt("resume")
            onPauseCount = savedInstanceState.getInt("pause")
            onStopCount = savedInstanceState.getInt("stop")
            onDestroyCount = savedInstanceState.getInt("destroy")
        }

        onCreateCount++
        Log.d("Lifecycle", "onCreate chamado")

        btnReset.setOnClickListener {
            reset()
        }

        atualizarTela()
    }

    override fun onStart() {
        super.onStart()
        onStartCount++
        Log.d("Lifecycle", "onStart chamado")
        atualizarTela()
    }

    override fun onResume() {
        super.onResume()
        onResumeCount++
        Log.d("Lifecycle", "onResume chamado")
        atualizarTela()
    }

    override fun onPause() {
        super.onPause()
        onPauseCount++
        Log.d("Lifecycle", "onPause chamado")
    }

    override fun onStop() {
        super.onStop()
        onStopCount++
        Log.d("Lifecycle", "onStop chamado")
    }

    override fun onDestroy() {
        super.onDestroy()
        onDestroyCount++
        Log.d("Lifecycle", "onDestroy chamado")
    }

    // salva antes de destruir (rotação)
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)

        outState.putInt("create", onCreateCount)
        outState.putInt("start", onStartCount)
        outState.putInt("resume", onResumeCount)
        outState.putInt("pause", onPauseCount)
        outState.putInt("stop", onStopCount)
        outState.putInt("destroy", onDestroyCount)
    }

    private fun atualizarTela() {
        tvCreate.text = "onCreate: $onCreateCount"
        tvStart.text = "onStart: $onStartCount"
        tvResume.text = "onResume: $onResumeCount"
        tvPause.text = "onPause: $onPauseCount"
        tvStop.text = "onStop: $onStopCount"
        tvDestroy.text = "onDestroy: $onDestroyCount"
    }

    private fun reset() {
        onCreateCount = 0
        onStartCount = 0
        onResumeCount = 0
        onPauseCount = 0
        onStopCount = 0
        onDestroyCount = 0
        atualizarTela()
    }
}