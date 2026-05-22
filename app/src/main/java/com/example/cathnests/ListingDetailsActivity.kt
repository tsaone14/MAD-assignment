package com.example.cathnests

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ListingDetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_listing_details)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val imgListing = findViewById<ImageView>(R.id.imgListing)
        val txtListingTitle = findViewById<TextView>(R.id.txtListingTitle)
        val txtListingPrice = findViewById<TextView>(R.id.txtListingPrice)
        val txtListingInfo = findViewById<TextView>(R.id.txtListingInfo)
        val btnReserve = findViewById<Button>(R.id.btnReserve)
        val btnChat = findViewById<Button>(R.id.btnChat)

        val title = intent.getStringExtra("title") ?: "No title"
        val price = intent.getIntExtra("price", 0)
        val location = intent.getStringExtra("location") ?: "Unknown"
        val type = intent.getStringExtra("type") ?: "Unknown"
        val amenities = intent.getStringExtra("amenities") ?: "None"
        val availableDate = intent.getStringExtra("availableDate") ?: "Unknown"
        val deposit = intent.getIntExtra("deposit", 0)

        val prefs = getSharedPreferences("reservations", MODE_PRIVATE)
        val isReserved = prefs.getBoolean(title, false)

        txtListingTitle.text = title
        txtListingPrice.text = "P$price per month"

        when (title) {
            "Modern Studio" -> imgListing.setImageResource(R.drawable.house1)
            "Single Room" -> imgListing.setImageResource(R.drawable.house2)
            "Shared Apartment" -> imgListing.setImageResource(R.drawable.house3)
            "Bachelor Pad" -> imgListing.setImageResource(R.drawable.house4)
            "Student Room" -> imgListing.setImageResource(R.drawable.house_sample)
            else -> imgListing.setImageResource(R.drawable.house1)
        }

        txtListingInfo.text =
            "Location: $location\n" +
                    "Type: $type\n" +
                    "Amenities: $amenities\n" +
                    "Available: $availableDate\n" +
                    "Deposit: P$deposit\n" +
                    "Status: ${if (isReserved) "Reserved" else "Available"}"

        if (isReserved) {
            btnReserve.text = "Already Reserved"
            btnReserve.isEnabled = false
        }

        btnReserve.setOnClickListener {
            val intent = Intent(this, ReservationActivity::class.java)
            intent.putExtra("title", title)
            intent.putExtra("deposit", deposit)
            startActivity(intent)
        }

        btnChat.setOnClickListener {
            Toast.makeText(this, "Chat button clicked", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, ChatActivity::class.java))
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}