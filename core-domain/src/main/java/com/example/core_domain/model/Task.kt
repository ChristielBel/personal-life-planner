package com.example.core_domain.model

data class Task(
    val id: Long,
    val title: String,
    val isCompleted: Boolean,
    val date: String
)