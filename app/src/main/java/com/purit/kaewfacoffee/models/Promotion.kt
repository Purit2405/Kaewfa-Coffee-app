package com.purit.kaewfacoffee.models

import java.io.Serializable

data class Promotion(
    val id: Int,
    val name: String,
    val description: String,
    val points: Int,
    val imageRes: Int,

    // ⭐ เงื่อนไข
    val newMemberOnly: Boolean = false,
    val maxRedeem: Int = 1,

    // ⭐ ประเภทของรางวัล
    val rewardType: RewardType = RewardType.PRODUCT
) : Serializable
