package com.example.assignmentproject

import android.app.DatePickerDialog
import android.icu.util.Calendar
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText

class SignUp : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_up)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val Fullname = findViewById<TextInputEditText>(R.id.Fullname)
        val email = findViewById<TextInputEditText>(R.id.Email)
        val gender = findViewById<RadioGroup>(R.id.genderGroup)
        val username = findViewById<TextInputEditText>(R.id.Username)
        val password = findViewById<EditText>(R.id.Password)
        val cpassowrd = findViewById<EditText>(R.id.confirmPassword)
        val btndatepick= findViewById<Button>(R.id.btnPickDate)
        val bdatelbl = findViewById<TextView>(R.id.bdatelbl)
        val submitbtn = findViewById<Button>(R.id.Submitbtn)
        btndatepick.setOnClickListener {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val datePicker = DatePickerDialog(
                this,
                { _, selectedYear, selectedMonth, selectedDay ->

                    val date = "${selectedDay}/${selectedMonth + 1}/$selectedYear"
                    bdatelbl.text = "BirthDate: $date"
                },
                year,
                month,
                day
            )
            datePicker.show()

        }



        submitbtn.setOnClickListener {
            val name = Fullname.text.toString()
            val email = email.text.toString()
            val gender = gender.checkedRadioButtonId
            val uname = username.text.toString()
            val password = password.text.toString()
            val cpassword = cpassowrd.text.toString()

            if (gender == -1){
                Toast.makeText(this,"Please select your gender", Toast.LENGTH_SHORT)
            }
            else{
                Toast.makeText(this,"Gender: $gender", Toast.LENGTH_SHORT)
            }

        }

    }
}