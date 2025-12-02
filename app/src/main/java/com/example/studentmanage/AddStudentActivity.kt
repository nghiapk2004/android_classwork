package com.example.studentmanage

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddStudentActivity : AppCompatActivity() {

    private lateinit var studentIdInput: EditText
    private lateinit var fullNameInput: EditText
    private lateinit var phoneInput: EditText
    private lateinit var addressInput: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_student)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.add_student_title)

        studentIdInput = findViewById(R.id.inputStudentId)
        fullNameInput = findViewById(R.id.inputFullName)
        phoneInput = findViewById(R.id.inputPhone)
        addressInput = findViewById(R.id.inputAddress)

        findViewById<Button>(R.id.buttonSaveStudent).setOnClickListener {
            saveStudent()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }

    private fun saveStudent() {
        val studentId = studentIdInput.text.toString().trim()
        val fullName = fullNameInput.text.toString().trim()
        val phone = phoneInput.text.toString().trim()
        val address = addressInput.text.toString().trim()

        if (fullName.isBlank() || phone.isBlank() || address.isBlank()) {
            Toast.makeText(this, R.string.error_empty_fields, Toast.LENGTH_SHORT).show()
            return
        }

        val idToUse = if (studentId.isBlank()) {
            val nextNumber = StudentRepository.getAll().size + 1
            "SV" + nextNumber.toString().padStart(3, '0')
        } else {
            studentId
        }

        val newStudent = Student(idToUse, fullName, phone, address)
        StudentRepository.add(newStudent)
        Toast.makeText(this, R.string.student_added, Toast.LENGTH_SHORT).show()
        finish()
    }
}
