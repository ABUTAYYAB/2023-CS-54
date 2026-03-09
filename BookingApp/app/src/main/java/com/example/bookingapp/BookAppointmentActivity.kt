package com.example.bookingapp

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class BookAppointmentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_book_appointment)

        val etName = findViewById<EditText>(R.id.etName)
        val etPhone = findViewById<EditText>(R.id.etPhone)
        val etEmail = findViewById<EditText>(R.id.etEmail)

        val spinnerType = findViewById<Spinner>(R.id.spinnerType)
        val datePicker = findViewById<DatePicker>(R.id.datePicker)
        val timePicker = findViewById<TimePicker>(R.id.timePicker)

        val radioGender = findViewById<RadioGroup>(R.id.radioGender)
        val checkTerms = findViewById<CheckBox>(R.id.checkTerms)

        val btnConfirm = findViewById<Button>(R.id.btnConfirm)

        // Spinner options
        val appointmentTypes = arrayOf(
            "Select Appointment Type",
            "Doctor Consultation",
            "Dentist Appointment",
            "Eye Specialist",
            "Skin Specialist",
            "General Checkup"
        )

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, appointmentTypes)
        spinnerType.adapter = adapter


        btnConfirm.setOnClickListener {

            val name = etName.text.toString()
            val phone = etPhone.text.toString()
            val email = etEmail.text.toString()

            val appointmentType = spinnerType.selectedItem.toString()

            val day = datePicker.dayOfMonth
            val month = datePicker.month + 1
            val year = datePicker.year
            val date = "$day/$month/$year"

            val hour = timePicker.hour
            val minute = timePicker.minute
            val time = "$hour:$minute"

            val selectedGenderId = radioGender.checkedRadioButtonId

            var gender = ""

            if (selectedGenderId != -1) {
                val radioButton = findViewById<RadioButton>(selectedGenderId)
                gender = radioButton.text.toString()
            }

            // Validation
            if (name.isEmpty()) {
                Toast.makeText(this, "Please enter name", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (phone.isEmpty()) {
                Toast.makeText(this, "Please enter phone number", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (email.isEmpty()) {
                Toast.makeText(this, "Please enter email", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (appointmentType == "Select Appointment Type") {
                Toast.makeText(this, "Please select appointment type", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!checkTerms.isChecked) {
                Toast.makeText(this, "Please accept terms and conditions", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Send data to confirmation screen
            val intent = Intent(this, ConfirmationActivity::class.java)

            intent.putExtra("name", name)
            intent.putExtra("phone", phone)
            intent.putExtra("email", email)
            intent.putExtra("type", appointmentType)
            intent.putExtra("date", date)
            intent.putExtra("time", time)
            intent.putExtra("gender", gender)

            startActivity(intent)

        }

    }
}