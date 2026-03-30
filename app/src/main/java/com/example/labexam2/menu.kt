package com.example.labexam2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class menu : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menu)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.Menu)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val btnNavigateProfile: ImageView = findViewById(R.id.p2)
        btnNavigateProfile.setOnClickListener {
            val intent = Intent(this, profile::class.java)
            startActivity(intent)
        }
        val btnNavigatehome: ImageView = findViewById(R.id.ho)
        btnNavigatehome.setOnClickListener {
            val intent = Intent(this, home::class.java)
            startActivity(intent)
        }
        val btnNavigateveg: Button = findViewById(R.id.veg7)
        btnNavigateveg.setOnClickListener {
            val intent = Intent(this, CheckoutPage::class.java)
            startActivity(intent)
        }
        val btnNavigatedosa: Button = findViewById(R.id.dosa6)
        btnNavigatedosa.setOnClickListener {
            val intent = Intent(this, CheckoutPage::class.java)
            startActivity(intent)
        }
        val btnNavigateidly: Button = findViewById(R.id.idly6)
        btnNavigateidly.setOnClickListener {
            val intent = Intent(this, CheckoutPage::class.java)
            startActivity(intent)
        }
        val btnNavigateMutton: Button = findViewById(R.id.Mutton6)
        btnNavigateMutton.setOnClickListener {
            val intent = Intent(this, CheckoutPage::class.java)
            startActivity(intent)
        }
        val btnNavigateegg: Button = findViewById(R.id.egg6)
        btnNavigateegg.setOnClickListener {
            val intent = Intent(this, CheckoutPage::class.java)
            startActivity(intent)
        }
        val btnNavigatec: Button = findViewById(R.id.c6)
        btnNavigatec.setOnClickListener {
            val intent = Intent(this, CheckoutPage::class.java)
            startActivity(intent)
        }
        val btnNavigatefish_curry: Button = findViewById(R.id.f6)
        btnNavigatefish_curry.setOnClickListener {
            val intent = Intent(this, CheckoutPage::class.java)
            startActivity(intent)
        }
        val btnNavigatep: Button = findViewById(R.id.pa6)
        btnNavigatep.setOnClickListener {
            val intent = Intent(this, CheckoutPage::class.java)
            startActivity(intent)
        }
    }
}