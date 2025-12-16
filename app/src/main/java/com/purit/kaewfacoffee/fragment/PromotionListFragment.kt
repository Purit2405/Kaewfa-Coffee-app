package com.purit.kaewfacoffee.fragment

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.purit.kaewfacoffee.R
import com.purit.kaewfacoffee.adapters.PromotionAdapter
import com.purit.kaewfacoffee.models.Promotion
import com.purit.kaewfacoffee.models.RewardType

class PromotionListFragment : Fragment(R.layout.fragment_promotion_list) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recycler = view.findViewById<RecyclerView>(R.id.recycler)

        val promotions = listOf(

            // 🎁 สมาชิกใหม่ รับแต้มฟรี 500 (รับได้ครั้งเดียว)
            Promotion(
                id = 100,
                name = "แต้มต้อนรับสมาชิกใหม่",
                description = "รับแต้มฟรี 500 สำหรับสมาชิกใหม่",
                points = 500,
                imageRes = R.drawable.ic_gift,
                rewardType = RewardType.POINT,
                newMemberOnly = true,
                maxRedeem = 1
            ),

            // ☕ แลกเครื่องดื่ม (แลกได้ไม่จำกัด)
            Promotion(
                id = 1,
                name = "Milk Green Tea",
                description = "แลกรับเครื่องดื่มฟรี",
                points = 300,
                imageRes = R.drawable.milk_green_tea,
                rewardType = RewardType.PRODUCT,
                newMemberOnly = false,
                maxRedeem = 0
            ),

            // ☕ แลกได้แค่ 3 ครั้ง
            Promotion(
                id = 2,
                name = "Coffee Latte",
                description = "แลกได้สูงสุด 3 ครั้ง",
                points = 250,
                imageRes = R.drawable.milk_green_tea,
                rewardType = RewardType.PRODUCT,
                newMemberOnly = false,
                maxRedeem = 3
            )
        )

        recycler.layoutManager = LinearLayoutManager(requireContext())
        recycler.adapter = PromotionAdapter(promotions) { promotion ->
            openDetail(promotion)
        }
    }

    private fun openDetail(promotion: Promotion) {
        parentFragmentManager.beginTransaction()
            .replace(
                R.id.fragment_container,
                PromotionDetailFragment.newInstance(promotion)
            )
            .addToBackStack(null)
            .commit()
    }
}
