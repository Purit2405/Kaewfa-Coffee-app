package com.purit.kaewfacoffee.data

import com.purit.kaewfacoffee.models.PointHistory
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object PointRepository {

    // ===============================
    // State
    // ===============================
    private var totalPoints = 2000
    private var isNewMember = true

    // promotionId -> จำนวนครั้งที่เคยรับ / แลก
    private val redeemedCountMap = mutableMapOf<Int, Int>()

    private val histories = mutableListOf<PointHistory>()

    // ===============================
    // Getter
    // ===============================
    fun getPoints(): Int = totalPoints

    fun getHistory(): List<PointHistory> = histories.reversed()

    fun isNewMember(): Boolean = isNewMember

    fun getRedeemCount(promotionId: Int): Int =
        redeemedCountMap[promotionId] ?: 0

    // ===============================
    // Earn Point (รับแต้ม)
    // ===============================
    fun earn(
        title: String,
        points: Int,
        promotionId: Int,
        newMemberOnly: Boolean,
        maxRedeem: Int
    ): Result {

        // ❌ เฉพาะสมาชิกใหม่
        if (newMemberOnly && !isNewMember) {
            return Result.NOT_NEW_MEMBER
        }

        // ❌ เกินจำนวนที่กำหนด (ถ้า maxRedeem > 0)
        val currentCount = getRedeemCount(promotionId)
        if (maxRedeem > 0 && currentCount >= maxRedeem) {
            return Result.EXCEEDED_LIMIT
        }

        // ✅ รับแต้ม
        totalPoints += points
        redeemedCountMap[promotionId] = currentCount + 1

        histories.add(
            PointHistory(
                title = title,
                date = now(),
                pointChange = points,
                promotionId = promotionId,
                promotionName = title
            )
        )

        // หลังรับครั้งแรก → ไม่ใช่สมาชิกใหม่
        isNewMember = false

        return Result.SUCCESS
    }

    // ===============================
    // Redeem Product (แลกสินค้า)
    // ===============================
    fun redeem(
        title: String,
        points: Int,
        promotionId: Int,
        newMemberOnly: Boolean,
        maxRedeem: Int
    ): Result {

        // ❌ เฉพาะสมาชิกใหม่
        if (newMemberOnly && !isNewMember) {
            return Result.NOT_NEW_MEMBER
        }

        // ❌ แต้มไม่พอ
        if (totalPoints < points) {
            return Result.NOT_ENOUGH_POINTS
        }

        // ❌ เกินจำนวนที่กำหนด (ถ้า maxRedeem > 0)
        val currentCount = getRedeemCount(promotionId)
        if (maxRedeem > 0 && currentCount >= maxRedeem) {
            return Result.EXCEEDED_LIMIT
        }

        // ✅ แลกได้
        totalPoints -= points
        redeemedCountMap[promotionId] = currentCount + 1

        histories.add(
            PointHistory(
                title = title,
                date = now(),
                pointChange = -points,
                promotionId = promotionId,
                promotionName = title
            )
        )

        isNewMember = false

        return Result.SUCCESS
    }

    // ===============================
    // Utils
    // ===============================
    private fun now(): String {
        val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
        return sdf.format(Date())
    }

    // ===============================
    // Result
    // ===============================
    enum class Result {
        SUCCESS,
        NOT_NEW_MEMBER,
        EXCEEDED_LIMIT,
        NOT_ENOUGH_POINTS
    }
}
