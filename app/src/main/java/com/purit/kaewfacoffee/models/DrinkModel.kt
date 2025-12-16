package com.purit.kaewfacoffee.models

import java.io.Serializable

data class DrinkModel(
    val id: Int,
    val name: String,
    val category: DrinkCategory,
    val imageResId: Int,
    val description: String,
    val price: Double,
    val rating: Float,
    val ratingCount: Int
) : Serializable
