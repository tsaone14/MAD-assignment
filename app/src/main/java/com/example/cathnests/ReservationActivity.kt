package com.example.cathnests

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random
import android.widget.ArrayAdapter
import android.widget.Spinner

class ReservationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reservation)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        val edtCardNumber = findViewById<EditText>(R.id.edtCardNumber)
        val edtExpiry = findViewById<EditText>(R.id.edtExpiry)
        val edtCvv = findViewById<EditText>(R.id.edtCvv)
        val spinnerPaymentPlan = findViewById<Spinner>(R.id.spinnerPaymentPlan)

        val paymentPlans = arrayOf("Full Deposit Payment", "50% Deposit Now", "Monthly Payment Plan")
        val planAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, paymentPlans)
        planAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerPaymentPlan.adapter = planAdapter

        val txtReservationDetails = findViewById<TextView>(R.id.txtReservationDetails)
        val edtStudentName = findViewById<EditText>(R.id.edtStudentName)
        val edtPhone = findViewById<EditText>(R.id.edtPhone)
        val btnPayDeposit = findViewById<Button>(R.id.btnPayDeposit)

        val title = intent.getStringExtra("title") ?: "Selected Room"
        val deposit = intent.getIntExtra("deposit", 0)

        txtReservationDetails.text =
            "$title\nDeposit Required: P$deposit\nStatus: Available"

        btnPayDeposit.setOnClickListener {
            val name = edtStudentName.text.toString().trim()
            val phone = edtPhone.text.toString().trim()

            if (name.isEmpty() || phone.isEmpty()) {
                Toast.makeText(this, "Please enter all details", Toast.LENGTH_SHORT).show()
            } else {
                val cardNumber = edtCardNumber.text.toString().trim()
                val expiry = edtExpiry.text.toString().trim()
                val cvv = edtCvv.text.toString().trim()
                val paymentPlan = spinnerPaymentPlan.selectedItem.toString()

                if (
                    name.isEmpty() ||
                    phone.isEmpty() ||
                    cardNumber.length != 16 ||
                    expiry.isEmpty() ||
                    cvv.length != 3
                ) {

                    Toast.makeText(
                        this,
                        "Please enter valid payment details",
                        Toast.LENGTH_SHORT
                    ).show()

                } else {

                    val reference = "CN-${Random.nextInt(10000, 99999)}"

                    val prefs = getSharedPreferences("reservations", MODE_PRIVATE)
                    prefs.edit().putBoolean(title, true).apply()

                    txtReservationDetails.text =
                        "$title\nDeposit Paid: P$deposit\nPayment Plan: $paymentPlan\nStatus: Reserved\nReference: $reference"

                    btnPayDeposit.isEnabled = false
                    btnPayDeposit.text = "Reserved"

                    Toast.makeText(
                        this,
                        "Payment successful! Ref: $reference",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}