package com.sparko.matule.domain

data class Project(
    val id: Long,
    val name: String,
    val type: String,
    val startDate: String,
    val endDate: String,
    val assignee: String,
    val source: String,
    val category: String,
    val email: String,
    val photoUri: String,
)