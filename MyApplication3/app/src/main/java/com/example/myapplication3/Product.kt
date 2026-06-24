package com.example.myapplication3

data class Product(
    val id: Int,
    val name: String,
    val price: Int,
    val isFavorite: Boolean = false,
    val isInCart: Boolean = false
)
