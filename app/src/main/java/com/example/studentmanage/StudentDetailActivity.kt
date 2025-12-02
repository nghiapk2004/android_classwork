package com.example.studentmanage

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class StudentDetailActivity : AppCompatActivity() {

    private lateinit var studentIdInput: EditText
    private lateinit var fullNameInput: EditText
    private lateinit var phoneInput: EditText
    private lateinit var addressInput: EditText
    private var currentStudent: Student? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_detail)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.student_detail_title)

        studentIdInput = findViewById(R.id.detailStudentId)
        fullNameInput = findViewById(R.id.detailFullName)
        phoneInput = findViewById(R.id.detailPhone)
        addressInput = findViewById(R.id.detailAddress)

        val studentId = intent.getStringExtra(EXTRA_STUDENT_ID)
        loadStudent(studentId)

        findViewById<Button>(R.id.buttonUpdateStudent).setOnClickListener {
            updateStudent()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }

    private fun loadStudent(studentId: String?) {
        currentStudent = studentId?.let { StudentRepository.findById(it) }
        if (currentStudent == null) {
            Toast.makeText(this, R.string.error_student_not_found, Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        studentIdInput.setText(currentStudent?.studentId)
        studentIdInput.isEnabled = false
        fullNameInput.setText(currentStudent?.fullName)
        phoneInput.setText(currentStudent?.phone)
        addressInput.setText(currentStudent?.address)
    }

    private fun updateStudent() {
        val student = currentStudent ?: return
        val fullName = fullNameInput.text.toString().trim()
        val phone = phoneInput.text.toString().trim()
        val address = addressInput.text.toString().trim()

        if (fullName.isBlank() || phone.isBlank() || address.isBlank()) {
            Toast.makeText(this, R.string.error_empty_fields, Toast.LENGTH_SHORT).show()
            return
        }

        val updated = student.copy(fullName = fullName, phone = phone, address = address)
        StudentRepository.update(updated)
        Toast.makeText(this, R.string.student_updated, Toast.LENGTH_SHORT).show()
        finish()
    }

    companion object {
        const val EXTRA_STUDENT_ID = "extra_student_id"
    }
}
