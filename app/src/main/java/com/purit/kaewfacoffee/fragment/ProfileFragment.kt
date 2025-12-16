package com.purit.kaewfacoffee.fragment

import android.app.Activity
import android.content.Intent
import android.content.SharedPreferences
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import com.purit.kaewfacoffee.R

class ProfileFragment : Fragment(R.layout.fragment_profile) {

    private lateinit var profileImage: ImageView
    private lateinit var profileName: TextView
    private lateinit var profileEmail: TextView

    private lateinit var prefs: SharedPreferences

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        prefs = requireContext().getSharedPreferences("profile_prefs", 0)

        // ===== bind views =====
        profileImage = view.findViewById(R.id.profile_image)
        profileName = view.findViewById(R.id.profile_name)
        profileEmail = view.findViewById(R.id.profile_email)

        val btnEditImage = view.findViewById<ImageView>(R.id.profile_image).parent as View
        val signOutLayout = view.findViewById<LinearLayout>(R.id.sign_out_layout)

        // ===== load saved data =====
        loadProfile()

        // ===== click change image =====
        btnEditImage.setOnClickListener {
            openGallery()
        }

        // ===== click change name =====
        profileName.setOnClickListener {
            showEditDialog(
                title = "แก้ไขชื่อ",
                currentValue = profileName.text.toString()
            ) { newName ->
                profileName.text = newName
                prefs.edit().putString("name", newName).apply()
            }
        }

        // ===== click change email =====
        profileEmail.setOnClickListener {
            showEditDialog(
                title = "แก้ไขอีเมล",
                currentValue = profileEmail.text.toString()
            ) { newEmail ->
                profileEmail.text = newEmail
                prefs.edit().putString("email", newEmail).apply()
            }
        }

        // ===== sign out =====
        signOutLayout.setOnClickListener {
            requireActivity().finish()
        }
    }

    // ===============================
    // Load profile from SharedPrefs
    // ===============================
    private fun loadProfile() {
        profileName.text = prefs.getString("name", "Thanawut Phumchalao")
        profileEmail.text = prefs.getString("email", "Thanawut@gmail.com")

        val imageUri = prefs.getString("image_uri", null)
        if (imageUri != null) {
            profileImage.setImageURI(Uri.parse(imageUri))
        }
    }

    // ===============================
    // Edit dialog
    // ===============================
    private fun showEditDialog(
        title: String,
        currentValue: String,
        onSave: (String) -> Unit
    ) {
        val editText = EditText(requireContext())
        editText.setText(currentValue)

        AlertDialog.Builder(requireContext())
            .setTitle(title)
            .setView(editText)
            .setPositiveButton("บันทึก") { _, _ ->
                onSave(editText.text.toString())
            }
            .setNegativeButton("ยกเลิก", null)
            .show()
    }

    // ===============================
    // Image picker
    // ===============================
    private val imagePicker =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
            if (it.resultCode == Activity.RESULT_OK) {
                val uri = it.data?.data ?: return@registerForActivityResult
                profileImage.setImageURI(uri)
                prefs.edit().putString("image_uri", uri.toString()).apply()
            }
        }

    private fun openGallery() {
        val intent = Intent(Intent.ACTION_PICK)
        intent.type = "image/*"
        imagePicker.launch(intent)
    }
}
