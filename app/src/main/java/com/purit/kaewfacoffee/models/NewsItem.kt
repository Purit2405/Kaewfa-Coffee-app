package com.purit.kaewfacoffee.models

sealed class NewsItem {

    data class DateHeader(
        val date: String
    ) : NewsItem()

    data class NewsContent(
        val imageRes: Int,
        val category: NewsCategory
    ) : NewsItem()
}

enum class NewsCategory {
    TEMPLE,   // การแจ้งเตือนของวัด
    CAFE      // การแจ้งเตือนของร้านกาแฟ
}
