package com.example.taskmanager   //  ✅ primeiro linha, sem nada antes

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class TaskMasterActivity : AppCompatActivity() {

    private lateinit var etNovaTarefa: EditText
    private lateinit var btnAdicionar: Button
    private lateinit var rvTarefas: RecyclerView
    private val listaTarefas = mutableListOf<Tarefa>()
    private lateinit var adapter: TarefaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_task_master)

        etNovaTarefa = findViewById(R.id.etNovaTarefa)
        btnAdicionar = findViewById(R.id.btnAdicionar)
        rvTarefas = findViewById(R.id.rvTarefas)

        adapter = TarefaAdapter(listaTarefas)
        rvTarefas.layoutManager = LinearLayoutManager(this)
        rvTarefas.adapter = adapter

        btnAdicionar.setOnClickListener {
            val texto = etNovaTarefa.text.toString().trim()
            if (texto.isEmpty()) {
                Toast.makeText(this, "Digite uma tarefa!", Toast.LENGTH_SHORT).show()
            } else {
                listaTarefas.add(Tarefa(texto))
                adapter.notifyItemInserted(listaTarefas.size - 1)
                etNovaTarefa.text.clear()
            }
        }
    }
}