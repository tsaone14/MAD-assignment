package com.example.cathnests

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class ChatActivity : AppCompatActivity() {

    private val landlordReplies = listOf(
        "Thank you for your message.",
        "Yes, the room is still available.",
        "The deposit is required before moving in.",
        "You can schedule a viewing this weekend.",
        "Utilities are included in the rental price.",
        "The apartment is close to campus.",
        "Parking is available for tenants.",
        "WiFi is already installed.",
        "Please let me know if you have more questions.",
        "The room can be reserved immediately."
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chat)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val txtChatMessages = findViewById<TextView>(R.id.txtChatMessages)
        val edtMessage = findViewById<EditText>(R.id.edtMessage)
        val btnSendMessage = findViewById<Button>(R.id.btnSendMessage)

        txtChatMessages.text =
            "Landlord: Hello 👋 Welcome to CathNests.\n" +
                    "Landlord: How can I help you today?\n"

        btnSendMessage.setOnClickListener {

            val message = edtMessage.text.toString().trim()

            if (message.isNotEmpty()) {

                txtChatMessages.append("\n\nYou: $message")

                val reply = when {

                    message.contains("price", ignoreCase = true) ->
                        "The rental price includes water and electricity."

                    message.contains("deposit", ignoreCase = true) ->
                        "The deposit must be paid before moving in."

                    message.contains("wifi", ignoreCase = true) ->
                        "Yes, WiFi is available in the apartment."

                    message.contains("location", ignoreCase = true) ->
                        "The apartment is located close to the university."

                    message.contains("available", ignoreCase = true) ->
                        "Yes, the room is still available."

                    message.contains("viewing", ignoreCase = true) ->
                        "You can schedule a viewing this weekend."

                    message.contains("parking", ignoreCase = true) ->
                        "Parking is available for all tenants."

                    message.contains("hello", ignoreCase = true) ->
                        "Hello 👋 How can I help you today?"

                    else ->
                        "Thank you for your message. I will get back to you shortly."
                }

                txtChatMessages.append("\nLandlord: $reply")

                edtMessage.text.clear()
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}