package com.purit.kaewfacoffee.fragment

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.purit.kaewfacoffee.R
import com.purit.kaewfacoffee.adapters.PointHistoryAdapter
import com.purit.kaewfacoffee.data.PointRepository   // ✅ ต้อง import
import com.purit.kaewfacoffee.models.PointHistory


class PointFragment : Fragment(R.layout.fragment_points) {

    // ===== View =====
    private lateinit var txtPoint: TextView
    private lateinit var recycler: RecyclerView

    // ===== Adapter =====
    private lateinit var adapter: PointHistoryAdapter

    private fun openHistoryDetail(history: PointHistory) {
        parentFragmentManager.beginTransaction()
            .replace(
                R.id.fragment_container,
                PointHistoryDetailFragment.newInstance(history)
            )
            .addToBackStack(null)
            .commit()
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // bind view
        txtPoint = view.findViewById(R.id.text_points)
        recycler = view.findViewById(R.id.recycler_history)

        // ✅ สร้าง adapter ใน onViewCreated (ถูกต้องตาม Android lifecycle)
        adapter = PointHistoryAdapter(
            PointRepository.getHistory()
        ) { history ->
            openHistoryDetail(history)
        }



        recycler.layoutManager = LinearLayoutManager(requireContext())
        recycler.adapter = adapter

        // แสดงแต้มครั้งแรก
        updatePoint()

        // ปุ่มไปหน้าแลกโปรโมชั่น
        view.findViewById<Button>(R.id.btnRedeem).setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(
                    R.id.fragment_container,
                    PromotionListFragment()
                )
                .addToBackStack(null)
                .commit()
        }
    }

    override fun onResume() {
        super.onResume()
        // กลับมาหน้านี้ → รีเฟรชแต้ม + ประวัติ
        updatePoint()
        adapter.updateData(PointRepository.getHistory())
    }

    private fun updatePoint() {
        txtPoint.text = PointRepository.getPoints().toString()
    }
}
