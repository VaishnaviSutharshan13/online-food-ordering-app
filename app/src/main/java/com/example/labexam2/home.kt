package com.example.labexam2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class home : AppCompatActivity() {

    lateinit var m1: ImageView
    lateinit var p2:ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)

        // System bars padding
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.Home1)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnNavigateMenu: ImageView = findViewById(R.id.m1)
        btnNavigateMenu.setOnClickListener {
            val intent = Intent(this, menu::class.java)
            startActivity(intent)
        }

        val btnNavigateProfile: ImageView = findViewById(R.id.p2)
        btnNavigateProfile.setOnClickListener {
            val intent = Intent(this, profile::class.java)
            startActivity(intent)
        }


    }
}
