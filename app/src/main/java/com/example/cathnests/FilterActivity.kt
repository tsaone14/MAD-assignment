package com.example.cathnests

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import android.content.pm.PackageManager

class FilterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_filter)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            val channel = NotificationChannel(
                "CathNestsChannel",
                "CathNests Notifications",
                NotificationManager.IMPORTANCE_DEFAULT
            )

            channel.description = "Notifications for matching listings"

            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val edtMaxPrice = findViewById<EditText>(R.id.edtMaxPrice)
        val edtLocation = findViewById<EditText>(R.id.edtLocation)
        val edtDate = findViewById<EditText>(R.id.edtDate)
        val btnApplyFilter = findViewById<Button>(R.id.btnApplyFilter)

        btnApplyFilter.setOnClickListener {
            val intent = Intent(this, ListingsActivity::class.java)
            intent.putExtra("maxPrice", edtMaxPrice.text.toString().trim())
            intent.putExtra("location", edtLocation.text.toString().trim())
            intent.putExtra("date", edtDate.text.toString().trim())
            intent.putExtra("isFiltered", true)
            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
                checkSelfPermission(android.Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED
            ) {

                val builder = NotificationCompat.Builder(this, "CathNestsChannel")
                    .setSmallIcon(android.R.drawable.ic_dialog_info)
                    .setContentTitle("CathNests Match Found")
                    .setContentText("Listings matching your preferences are available.")
                    .setPriority(NotificationCompat.PRIORITY_DEFAULT)

                NotificationManagerCompat.from(this).notify(1, builder.build())
            }
            startActivity(intent)
            finish()
        }
    }
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}