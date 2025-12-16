package com.purit.kaewfacoffee.fragment

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.purit.kaewfacoffee.R
import com.purit.kaewfacoffee.data.PointRepository
import com.purit.kaewfacoffee.models.Promotion
import com.purit.kaewfacoffee.models.RewardType

class PromotionDetailFragment : Fragment(R.layout.fragment_promotion_detail) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // ===== รับ promotion =====
        val promotion = arguments?.getSerializable(ARG_PROMOTION) as? Promotion
            ?: return

        // ===== bind views =====
        val imageProduct = view.findViewById<ImageView>(R.id.image_product_photo)
        val txtName = view.findViewById<TextView>(R.id.text_menu_name)
        val txtDetail = view.findViewById<TextView>(R.id.text_menu_detail)
        val txtPoints = view.findViewById<TextView>(R.id.value_points_required)
        val btnConfirm = view.findViewById<Button>(R.id.button_confirm_receive)
        val btnCancel = view.findViewById<Button>(R.id.button_cancel)

        // ===== set data =====
        imageProduct.setImageResource(promotion.imageRes)
        txtName.text = promotion.name
        txtDetail.text = promotion.description

        txtPoints.text = when (promotion.rewardType) {
            RewardType.POINT -> "+${promotion.points} pts"
            RewardType.PRODUCT -> "${promotion.points} pts"
        }

        btnConfirm.text = when (promotion.rewardType) {
            RewardType.POINT -> "รับแต้ม"
            RewardType.PRODUCT -> "แลก"
        }

        // ===== กดรับ / แลก =====
        btnConfirm.setOnClickListener {

            val result = when (promotion.rewardType) {

                RewardType.POINT -> {
                    PointRepository.earn(
                        title = "รับแต้มจาก ${promotion.name}",
                        points = promotion.points,
                        promotionId = promotion.id,
                        newMemberOnly = promotion.newMemberOnly,
                        maxRedeem = promotion.maxRedeem
                    )
                }

                RewardType.PRODUCT -> {
                    PointRepository.redeem(
                        title = "แลก ${promotion.name}",
                        points = promotion.points,
                        promotionId = promotion.id,
                        newMemberOnly = promotion.newMemberOnly,
                        maxRedeem = promotion.maxRedeem
                    )
                }
            }

            when (result) {
                PointRepository.Result.SUCCESS -> {
                    Toast.makeText(requireContext(), "ทำรายการสำเร็จ", Toast.LENGTH_SHORT).show()
                    parentFragmentManager.popBackStack()
                }

                PointRepository.Result.NOT_NEW_MEMBER -> {
                    Toast.makeText(requireContext(), "เฉพาะสมาชิกใหม่เท่านั้น", Toast.LENGTH_SHORT).show()
                }

                PointRepository.Result.EXCEEDED_LIMIT -> {
                    Toast.makeText(requireContext(), "คุณใช้โปรโมชั่นนี้ครบแล้ว", Toast.LENGTH_SHORT).show()
                }

                PointRepository.Result.NOT_ENOUGH_POINTS -> {
                    Toast.makeText(requireContext(), "แต้มไม่เพียงพอ", Toast.LENGTH_SHORT).show()
                }
            }
        }

        // ===== ยกเลิก =====
        btnCancel.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }

    companion object {
        private const val ARG_PROMOTION = "promotion"

        fun newInstance(promotion: Promotion): PromotionDetailFragment {
            return PromotionDetailFragment().apply {
                arguments = Bundle().apply {
                    putSerializable(ARG_PROMOTION, promotion)
                }
            }
        }
    }
}
