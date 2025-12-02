package com.example.studentmanage

object StudentRepository {
    private val students = mutableListOf(
        Student("SV001", "Nguyen Van An", "0901234567", "Ha Noi"),
        Student("SV002", "Tran Thi Binh", "0907654321", "Da Nang"),
        Student("SV003", "Le Van Cuong", "0911111111", "Ho Chi Minh")
    )

    fun getAll(): List<Student> = students.toList()

    fun add(student: Student) {
        students.add(student)
    }

    fun findById(studentId: String): Student? = students.find { it.studentId == studentId }

    fun update(updated: Student) {
        val index = students.indexOfFirst { it.studentId == updated.studentId }
        if (index != -1) {
            students[index] = updated
        }
    }
}
