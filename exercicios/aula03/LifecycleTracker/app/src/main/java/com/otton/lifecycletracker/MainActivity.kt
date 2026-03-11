package com.otton.lifecycletracker

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private val TAG = "LifecycleTrackerLog"

    private var estadoTemp: Bundle? = null

    private lateinit var tvContadorOnCreate: TextView
    private lateinit var tvContadorOnStart: TextView
    private lateinit var tvContadorOnResume: TextView
    private lateinit var tvContadorOnPause: TextView
    private lateinit var tvContadorOnStop: TextView
    private lateinit var tvContadorOnRestart: TextView
    private lateinit var tvContadorOnDestroy: TextView

    private lateinit var btnZerar: Button

    private var contadorOnCreate = 0
    private var contadorOnStart = 0
    private var contadorOnResume = 0
    private var contadorOnPause = 0
    private var contadorOnStop = 0
    private var contadorOnRestart = 0
    private var contadorOnDestroy = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)
        Log.d(TAG, "onCreate")

        // Inicializar Views
        tvContadorOnCreate = findViewById(R.id.tvContadorOnCreate)
        tvContadorOnStart = findViewById(R.id.tvContadorOnStart)
        tvContadorOnResume = findViewById(R.id.tvContadorOnResume)
        tvContadorOnPause = findViewById(R.id.tvContadorOnPause)
        tvContadorOnStop = findViewById(R.id.tvContadorOnStop)
        tvContadorOnRestart = findViewById(R.id.tvContadorOnRestart)
        tvContadorOnDestroy = findViewById(R.id.tvContadorOnDestroy)

        btnZerar = findViewById(R.id.btnZerar)

        // Restaurar estado após rotação
        savedInstanceState?.let {
            contadorOnCreate = it.getInt("contadorOnCreate")
            contadorOnStart = it.getInt("contadorOnStart")
            contadorOnResume = it.getInt("contadorOnResume")
            contadorOnPause = it.getInt("contadorOnPause")
            contadorOnStop = it.getInt("contadorOnStop")
            contadorOnRestart = it.getInt("contadorOnRestart")
            contadorOnDestroy = it.getInt("contadorOnDestroy")
        }

        contadorOnCreate++
        atualizarUI()

        btnZerar.setOnClickListener { resetarContadores() }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun atualizarUI() {

        tvContadorOnCreate.text = "OnCreate: $contadorOnCreate"
        tvContadorOnStart.text = "OnStart: $contadorOnStart"
        tvContadorOnResume.text = "OnResume: $contadorOnResume"
        tvContadorOnPause.text = "OnPause: $contadorOnPause"
        tvContadorOnStop.text = "OnStop: $contadorOnStop"
        tvContadorOnRestart.text = "OnRestart: $contadorOnRestart"
        tvContadorOnDestroy.text = "OnDestroy: $contadorOnDestroy"
    }

    private fun resetarContadores() {
        contadorOnCreate = 0
        contadorOnStart = 0
        contadorOnResume = 0
        contadorOnPause = 0
        contadorOnStop = 0
        contadorOnRestart = 0
        contadorOnDestroy = 0

        atualizarUI()
    }

    override fun onSaveInstanceState(outState: Bundle) {

        super.onSaveInstanceState(outState)

        outState.putInt("contadorOnCreate", contadorOnCreate)
        outState.putInt("contadorOnStart", contadorOnStart)
        outState.putInt("contadorOnResume", contadorOnResume)
        outState.putInt("contadorOnPause", contadorOnPause)
        outState.putInt("contadorOnStop", contadorOnStop)
        outState.putInt("contadorOnRestart", contadorOnRestart)
        outState.putInt("contadorOnDestroy", contadorOnDestroy)

        estadoTemp = outState
    }

    override fun onStart() {
        super.onStart()

        contadorOnStart++
        atualizarUI()

        Log.d(TAG, "onStart")
    }

    override fun onResume() {
        super.onResume()

        contadorOnResume++
        atualizarUI()

        Log.d(TAG, "onResume")
    }

    override fun onPause() {
        super.onPause()

        contadorOnPause++
        atualizarUI()

        Log.d(TAG, "onPause")
    }

    override fun onStop() {
        super.onStop()

        contadorOnStop++
        atualizarUI()

        Log.d(TAG, "onStop")
    }

    override fun onRestart() {
        super.onRestart()

        contadorOnRestart++
        atualizarUI()

        Log.d(TAG, "onRestart")
    }

    override fun onDestroy() {

        contadorOnDestroy++

        estadoTemp?.putInt("contadorOnDestroy", contadorOnDestroy)

        Log.d(TAG, "onDestroy")

        super.onDestroy()
    }
}
