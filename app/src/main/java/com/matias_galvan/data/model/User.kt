package com.matias_galvan.data.model

data class User(
    val id: Int,
    val name: String,
    val email: String,
    val phone: String,
    val username: String,  // Campo adicional 1
    val website: String    // Campo adicional 2
)