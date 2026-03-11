package com.petrux081.lifecycleapp

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private var create = 0
    private var start = 0
    private var resume = 0
    private var pause = 0
    private var stop = 0
    private var destroy = 0
    private var restart = 0

    private lateinit var tvCreate:  TextView
    private lateinit var tvStart:  TextView
    private lateinit var tvResume:  TextView
    private lateinit var tvPause:  TextView
    private lateinit var tvStop:  TextView
    private lateinit var tvDestroy:  TextView
    private lateinit var tvRestart:  TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvCreate = findViewById(R.id.tvCreate)
        tvStart = findViewById(R.id.tvStart)
        tvResume = findViewById(R.id.tvResume)
        tvPause = findViewById(R.id.tvPause)
        tvStop = findViewById(R.id.tvStop)
        tvDestroy = findViewById(R.id.tvDestroy)
        tvRestart = findViewById(R.id.tvRestart)



        if(savedInstanceState != null){
            create = savedInstanceState.getInt("create")
            start = savedInstanceState.getInt("start")
            pause = savedInstanceState.getInt("pause")
            resume = savedInstanceState.getInt("resume")
            stop =  savedInstanceState.getInt("stop")
            destroy = savedInstanceState.getInt("destroy")
            restart = savedInstanceState.getInt("restart")
        }
        create++
        atualizarUI()


        }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)

        outState.putInt("create", create)
        outState.putInt("start", start)
        outState.putInt("resume", resume)
        outState.putInt("pause", pause)
        outState.putInt("stop", stop)
        outState.putInt("destroy", destroy)
    }

    override fun onStart() {
        super.onStart()
        start++
        atualizarUI()

    }

    override fun onResume() {
        super.onResume()
        resume++
        atualizarUI()


    }

    override fun onPause() {
        super.onPause()
        pause++
        atualizarUI()

    }

    override fun onStop() {
        super.onStop()
        stop++
        atualizarUI()

    }

    override fun onDestroy() {
        super.onDestroy()
        destroy++
        atualizarUI()

    }
    override fun onRestart(){
        super.onRestart()
        restart++
        atualizarUI()

    }
    private fun atualizarUI(){
        tvCreate.text="onCreate: $create"
        tvStart.text="onStart: $start"
        tvResume.text="onResume: $resume"
        tvPause.text="onPause: $pause"
        tvStop.text="onStop: $stop"
        tvDestroy.text="onDestroy: $destroy"
        tvRestart.text="onRestart: $restart"
    }

}