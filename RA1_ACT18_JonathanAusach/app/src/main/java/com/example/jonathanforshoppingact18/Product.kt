package com.example.jonathanforshoppingact18
import java.io.Serializable
data class Product(
    val name: String,
    val price: Double,
    val imageResID: Int,
    var quantity: Int = 0,
    var isSelected: Boolean = true
) : Serializable
