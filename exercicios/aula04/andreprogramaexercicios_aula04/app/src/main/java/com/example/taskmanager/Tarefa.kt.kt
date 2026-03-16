package com.example.taskmanager

data class Tarefa(
    val texto: String,
    var concluida: Boolean = false
)