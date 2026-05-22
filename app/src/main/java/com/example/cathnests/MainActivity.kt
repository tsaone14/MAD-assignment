package com.example.cathnests

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val btnBrowse = findViewById<Button>(R.id.btnBrowse)
        val btnSeedStudents = findViewById<Button>(R.id.btnSeedStudents)

        btnLogin.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }

        btnRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        btnBrowse.setOnClickListener {
            startActivity(Intent(this, ListingsActivity::class.java))
        }

        btnSeedStudents.setOnClickListener {
            startActivity(Intent(this, StudentSeederActivity::class.java))
        }
    }
}