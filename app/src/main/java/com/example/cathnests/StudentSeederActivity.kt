package com.example.cathnests

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class StudentSeederActivity : AppCompatActivity() {

    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val btnSeed = Button(this)
        btnSeed.text = "Add 50 Students to Firestore"
        setContentView(btnSeed)

        btnSeed.setOnClickListener {

            val students = listOf(
                "Cathy Makoba",
                "Brian Molefe",
                "Kagiso Moagi",
                "Neo Tshiamo",
                "Tshepo Dube",
                "Lorato Kgosi",
                "Mpho Sechele",
                "Boitumelo Keitumetse",
                "Kelebogile Phiri",
                "Tebogo Motsamai",
                "Aobakwe Mpho",
                "Refilwe Moeng",
                "Lesego Ramakgosi",
                "Katlego Modise",
                "Onalenna Segokgo",
                "Goitseone Molefi",
                "Karabo Pule",
                "Oarabile Dintwe",
                "Tumelo Rantao",
                "Amogelang Moagi",
                "Tshepiso Moyo",
                "Kagiso Tladi",
                "Kefilwe Mooketsi",
                "Oratile Molefi",
                "Keabetswe Motsumi",
                "Tlotlo Pheko",
                "Masego Dube",
                "Thato Mosweu",
                "Phenyo Marumo",
                "Lebo Seema",
                "Kagiso Balopi",
                "Neo Marapo",
                "Masego Phiri",
                "Bontle Kgosietsile",
                "Keorapetse Pule",
                "Gofaone Dube",
                "Tshepang Mooko",
                "Kelebogile Ramocha",
                "Lesedi Tsheko",
                "Olebogeng Matlho",
                "Mompati Molefi",
                "Kabo Rantao",
                "Oratile Motsamai",
                "Tumisang Pono",
                "Kagiso Dintwe",
                "Lorato Phefo",
                "Keitumetse Mmolotsi",
                "Neo Motswasele",
                "Karabo Mpho",
                "Boago Sechele"
            )

            students.forEachIndexed { index, name ->

                val student = hashMapOf(
                    "name" to name,
                    "email" to "student${index + 1}@cathnests.com",
                    "role" to "Student"
                )

                db.collection("students")
                    .document("student_${index + 1}")
                    .set(student)
            }

            Toast.makeText(
                this,
                "50 students added successfully",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}