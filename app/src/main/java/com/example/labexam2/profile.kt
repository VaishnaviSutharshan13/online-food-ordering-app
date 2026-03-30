package com.example.labexam2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class profile : AppCompatActivity() {
    lateinit var ho: ImageView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_profile)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.pv2)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val btnNavigatehome: ImageView = findViewById(R.id.ho)
        btnNavigatehome.setOnClickListener {
            val intent = Intent(this, home::class.java)
            startActivity(intent)
        }
        val btnNavigateMenu: ImageView = findViewById(R.id.m1)
        btnNavigateMenu.setOnClickListener {
            val intent = Intent(this, menu::class.java)
            startActivity(intent)
        }
        val btnNavigatefav: Button = findViewById(R.id.b2)
        btnNavigatefav.setOnClickListener {
            val intent = Intent(this, fav::class.java)
            startActivity(intent)
        }
        val btnNavigate: Button = findViewById(R.id.b3)
        btnNavigate.setOnClickListener {
            val intent = Intent(this, oderhistory::class.java)
            startActivity(intent)
        }
        val btnNavigatelogout: Button = findViewById(R.id.log)
        btnNavigatelogout.setOnClickListener {
            val intent = Intent(this, Register::class.java)
            startActivity(intent)
        }
    }
}