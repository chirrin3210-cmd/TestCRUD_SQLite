package com.example.testcrud.data.model

data class ProductModel(
    val id: Int = 0,
    val descripcion: String,
    val codigobarra: String,
    val precio: Double,
    val categoria: String,
    val marca: String,
    val talla: String
)
