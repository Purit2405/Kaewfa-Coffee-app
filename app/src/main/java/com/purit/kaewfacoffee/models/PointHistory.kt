package com.purit.kaewfacoffee.models

import java.io.Serializable

data class PointHistory(
    val title: String,
    val date: String,
    val pointChange: Int,
    val promotionName: String? = null,
    val promotionId: Int? = null
) : Serializable
