package com.example.bookingapp

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ConfirmationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_confirmation)

        val tvName = findViewById<TextView>(R.id.tvName)
        val tvPhone = findViewById<TextView>(R.id.tvPhone)
        val tvEmail = findViewById<TextView>(R.id.tvEmail)
        val tvType = findViewById<TextView>(R.id.tvType)
        val tvDate = findViewById<TextView>(R.id.tvDate)
        val tvTime = findViewById<TextView>(R.id.tvTime)
        val tvGender = findViewById<TextView>(R.id.tvGender)

        val name = intent.getStringExtra("name")
        val phone = intent.getStringExtra("phone")
        val email = intent.getStringExtra("email")
        val type = intent.getStringExtra("type")
        val date = intent.getStringExtra("date")
        val time = intent.getStringExtra("time")
        val gender = intent.getStringExtra("gender")

        tvName.text = "Name: $name"
        tvPhone.text = "Phone: $phone"
        tvEmail.text = "Email: $email"
        tvType.text = "Appointment Type: $type"
        tvDate.text = "Date: $date"
        tvTime.text = "Time: $time"
        tvGender.text = "Gender: $gender"
    }
}