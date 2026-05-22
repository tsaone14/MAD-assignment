package com.example.cathnests

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.cathnests.model.Listing

class ListingsActivity : AppCompatActivity() {


    private val listings = listOf(
        Listing("Modern Studio", 1800, "Block 6", "Studio", "WiFi, Parking", "2026-05-01", 1800),
        Listing("Single Room", 1200, "Tlokweng", "Room", "Water, Electricity", "2026-05-10", 1200),
        Listing("Shared Apartment", 1500, "Gaborone West", "Shared", "WiFi, Kitchen", "2026-06-01", 1500),
        Listing("Bachelor Pad", 2200, "Broadhurst", "Apartment", "WiFi, Security", "2026-05-20", 2200),
        Listing("Student Room", 1000, "Mogoditshane", "Room", "Water", "2026-04-30", 1000),
        Listing("Private Room", 1300, "Block 9", "Room", "WiFi, Water", "2026-06-05", 1300),
        Listing("Student Flat", 2500, "Phakalane", "Flat", "Security, Parking", "2026-06-15", 2500),
        Listing("Shared House", 1600, "Extension 12", "Shared", "Kitchen, WiFi", "2026-05-25", 1600),
        Listing("Affordable Room", 900, "Old Naledi", "Room", "Water", "2026-05-30", 900),
        Listing("Premium Apartment", 3500, "CBD", "Apartment", "WiFi, Security, Parking", "2026-07-01", 3500),

        Listing("Cozy Room", 1100, "Block 5", "Room", "Water, Electricity", "2026-06-03", 1100),
        Listing("Garden Cottage", 2800, "Extension 11", "Cottage", "Parking, Security", "2026-06-20", 2800),
        Listing("Backyard Room", 950, "Tsholofelo", "Room", "Water", "2026-05-18", 950),
        Listing("Two Bedroom Flat", 3200, "Block 8", "Flat", "WiFi, Parking, Kitchen", "2026-07-10", 3200),
        Listing("Quiet Study Room", 1400, "Kgale View", "Room", "WiFi, Desk, Water", "2026-06-12", 1400),
        Listing("Secure Apartment", 3000, "Gaborone North", "Apartment", "Security, Parking, WiFi", "2026-07-05", 3000),
        Listing("Budget Student Room", 850, "Naledi", "Room", "Water, Electricity", "2026-05-28", 850),
        Listing("Fully Furnished Studio", 2600, "Village", "Studio", "WiFi, Furniture, Kitchen", "2026-06-25", 2600),
        Listing("Shared Student House", 1700, "Block 7", "Shared", "WiFi, Kitchen, Water", "2026-06-18", 1700),
        Listing("Mini Apartment", 2400, "Partial", "Apartment", "Parking, Water", "2026-07-02", 2400),

        Listing("Luxury Studio", 3800, "Phakalane", "Studio", "WiFi, Security, Parking", "2026-07-15", 3800),
        Listing("Simple Single Room", 1000, "Metsimotlhabe", "Room", "Water, Electricity", "2026-05-22", 1000),
        Listing("Campus Nearby Room", 1500, "Block 3", "Room", "WiFi, Water", "2026-06-08", 1500),
        Listing("Open Plan Flat", 2700, "Broadhurst", "Flat", "Kitchen, Parking", "2026-06-30", 2700),
        Listing("Student Bachelor", 2100, "Extension 9", "Bachelor", "WiFi, Electricity", "2026-06-14", 2100),
        Listing("Furnished Room", 1600, "Tlokweng", "Room", "Furniture, Water, WiFi", "2026-06-09", 1600),
        Listing("Compact Studio", 1900, "Gaborone West", "Studio", "Kitchen, Water", "2026-05-27", 1900),
        Listing("Safe Student Nest", 1250, "Mogoditshane", "Room", "Security, Water", "2026-06-11", 1250),
        Listing("Executive Flat", 4000, "CBD", "Flat", "WiFi, Parking, Security", "2026-07-20", 4000),
        Listing("Small Cottage", 2300, "Block 10", "Cottage", "Parking, Water", "2026-06-22", 2300),

        Listing("Room with Ensuite", 2000, "Gaborone North", "Room", "Ensuite, WiFi, Water", "2026-07-01", 2000),
        Listing("Shared Girls Residence", 1450, "Block 6", "Shared", "Security, Water, Kitchen", "2026-06-16", 1450),
        Listing("Shared Boys Residence", 1450, "Block 6", "Shared", "Security, Water, Kitchen", "2026-06-16", 1450),
        Listing("Neat Student Room", 1150, "Old Naledi", "Room", "Water, Electricity", "2026-05-29", 1150),
        Listing("Quiet Apartment", 2900, "Extension 15", "Apartment", "WiFi, Parking", "2026-07-07", 2900),
        Listing("One Bedroom Flat", 3300, "Phakalane", "Flat", "Security, Kitchen, Parking", "2026-07-12", 3300),
        Listing("Economy Room", 800, "Metsimotlhabe", "Room", "Water", "2026-05-19", 800),
        Listing("Study Friendly Room", 1350, "Block 5", "Room", "WiFi, Desk, Electricity", "2026-06-06", 1350),
        Listing("Modern Shared Flat", 1750, "Village", "Shared", "Kitchen, WiFi, Water", "2026-06-27", 1750),
        Listing("Private Backyard Unit", 1850, "Tsholofelo", "Bachelor", "Water, Parking", "2026-06-28", 1850),

        Listing("Secure Student Room", 1550, "Block 8", "Room", "Security, Water, WiFi", "2026-06-19", 1550),
        Listing("Large Studio", 2750, "Gaborone West", "Studio", "Kitchen, Parking, WiFi", "2026-07-03", 2750),
        Listing("Affordable Shared Room", 750, "Naledi", "Shared", "Water, Electricity", "2026-05-21", 750),
        Listing("Landlord Managed Room", 1250, "Tlokweng", "Room", "Water, Security", "2026-06-04", 1250),
        Listing("Clean Bachelor Pad", 2250, "Partial", "Bachelor", "Kitchen, Parking", "2026-06-24", 2250),
        Listing("Premium Student Flat", 3600, "CBD", "Flat", "WiFi, Security, Parking", "2026-07-18", 3600),
        Listing("Simple Cottage", 2150, "Extension 12", "Cottage", "Water, Parking", "2026-06-21", 2150),
        Listing("Close to Transport Room", 1050, "Broadhurst", "Room", "Water, Electricity", "2026-05-26", 1050),
        Listing("Peaceful Studio", 2450, "Kgale View", "Studio", "WiFi, Parking", "2026-07-08", 2450),
        Listing("Student Home Unit", 1950, "Block 9", "Apartment", "WiFi, Kitchen, Water", "2026-06-29", 1950)
    )


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_listings)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val listView = findViewById<ListView>(R.id.listViewListings)
        val btnFilter = findViewById<Button>(R.id.btnFilter)

        btnFilter.setOnClickListener {
            startActivity(Intent(this, FilterActivity::class.java))
        }

        val maxPriceText = intent.getStringExtra("maxPrice") ?: ""
        val locationText = intent.getStringExtra("location") ?: ""
        val dateText = intent.getStringExtra("date") ?: ""

        var filteredListings = listings

        val maxPrice = maxPriceText.toIntOrNull()
        if (maxPrice != null) {
            filteredListings = filteredListings.filter {
                it.price <= maxPrice
            }
        }

        if (locationText.isNotEmpty()) {
            filteredListings = filteredListings.filter {
                it.location.contains(locationText, ignoreCase = true)
            }
        }

        if (dateText.isNotEmpty()) {
            filteredListings = filteredListings.filter {
                it.availableDate <= dateText
            }
        }

        if (
            maxPriceText.isNotEmpty() ||
            locationText.isNotEmpty() ||
            dateText.isNotEmpty()
        ) {
            Toast.makeText(
                this,
                "Found ${filteredListings.size} matching listings",
                Toast.LENGTH_SHORT
            ).show()
        }

        val listingTitles = if (filteredListings.isEmpty()) {
            listOf("No matching listings found")
        } else {
            filteredListings.map {
                "${it.title} - P${it.price} - ${it.location}"
            }
        }

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            listingTitles
        )

        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->

            if (filteredListings.isEmpty()) {
                Toast.makeText(this, "No listing selected", Toast.LENGTH_SHORT).show()
                return@setOnItemClickListener
            }

            val selectedListing = filteredListings[position]

            val intent = Intent(this, ListingDetailsActivity::class.java)

            intent.putExtra("title", selectedListing.title)
            intent.putExtra("price", selectedListing.price)
            intent.putExtra("location", selectedListing.location)
            intent.putExtra("type", selectedListing.type)
            intent.putExtra("amenities", selectedListing.amenities)
            intent.putExtra("availableDate", selectedListing.availableDate)
            intent.putExtra("deposit", selectedListing.deposit)

            startActivity(intent)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}