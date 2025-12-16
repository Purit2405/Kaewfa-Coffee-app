package com.purit.kaewfacoffee.fragment

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.purit.kaewfacoffee.R
import com.purit.kaewfacoffee.models.PointHistory
import com.purit.kaewfacoffee.models.Promotion
import kotlin.math.abs

class PointHistoryDetailFragment :
    Fragment(R.layout.fragment_point_history_detail) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val history =
            arguments?.getSerializable(ARG_HISTORY) as? PointHistory
                ?: return

        // ===== bind view =====
        val txtName =
            view.findViewById<TextView>(R.id.value_transaction_name)
        val txtDate =
            view.findViewById<TextView>(R.id.value_transaction_date_time)
        val txtPoint =
            view.findViewById<TextView>(R.id.value_point_amount)
        val txtPromotion =
            view.findViewById<TextView>(R.id.value_promotion_name)
        val btnViewPromo =
            view.findViewById<Button>(R.id.btn_view_promotion)

        // ===== set data =====
        txtName.text = history.title
        txtDate.text = history.date

        // ===== แต้ม + / - + สี =====
        txtPoint.text = "${history.pointChange} pts"
        txtPoint.background = null // ❌ ลบพื้นหลัง

        if (history.pointChange > 0) {
            txtPoint.setTextColor(Color.parseColor("#2E7D32")) // เขียว
        } else {
            txtPoint.setTextColor(Color.parseColor("#F44336")) // แดง
        }

        txtPromotion.text = history.promotionName ?: "-"

        // ===== ปุ่มดูรายละเอียดโปรโมชั่น =====
        if (history.promotionId == null) {
            btnViewPromo.isEnabled = false
            btnViewPromo.alpha = 0.4f
        } else {
            btnViewPromo.setOnClickListener {
                openPromotionDetail(history)
            }
        }
    }

    private fun openPromotionDetail(history: PointHistory) {
        val promotion = Promotion(
            id = history.promotionId!!,
            name = history.promotionName ?: "",
            description = "",
            points = abs(history.pointChange),
            imageRes = R.drawable.milk_green_tea
        )

        parentFragmentManager.beginTransaction()
            .replace(
                R.id.fragment_container,
                PromotionDetailFragment.newInstance(promotion)
            )
            .addToBackStack(null)
            .commit()
    }

    companion object {
        private const val ARG_HISTORY = "history"

        fun newInstance(history: PointHistory) =
            PointHistoryDetailFragment().apply {
                arguments = Bundle().apply {
                    putSerializable(ARG_HISTORY, history)
                }
            }
    }
}
