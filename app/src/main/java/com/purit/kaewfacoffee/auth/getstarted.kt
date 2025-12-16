package com.purit.kaewfacoffee.auth

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.purit.kaewfacoffee.R

class getstarted : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.auth_get_started)

        val btnGo = findViewById<Button>(R.id.btngotoregister)

        btnGo.setOnClickListener {
            startActivity(Intent(this, register::class.java))
        }
    }
}
