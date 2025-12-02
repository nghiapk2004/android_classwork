package com.example.studentmanage

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible

class MainActivity : AppCompatActivity() {

    private lateinit var studentListView: ListView
    private lateinit var adapter: StudentAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        adapter = StudentAdapter(this, StudentRepository.getAll())
        studentListView = findViewById(R.id.listStudents)
        studentListView.adapter = adapter
        studentListView.setOnItemClickListener { _, _, position, _ ->
            val student = adapter.getItem(position) ?: return@setOnItemClickListener
            openStudentDetail(student.studentId)
        }

        val emptyView = findViewById<android.view.View>(R.id.emptyView)
        studentListView.emptyView = emptyView
        emptyView.isVisible = adapter.isEmpty
    }

    override fun onResume() {
        super.onResume()
        refreshStudents()
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_add_student -> {
                startActivity(Intent(this, AddStudentActivity::class.java))
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun refreshStudents() {
        adapter.clear()
        adapter.addAll(StudentRepository.getAll())
        adapter.notifyDataSetChanged()
        findViewById<android.view.View>(R.id.emptyView).isVisible = adapter.isEmpty
    }

    private fun openStudentDetail(studentId: String) {
        val intent = Intent(this, StudentDetailActivity::class.java)
        intent.putExtra(StudentDetailActivity.EXTRA_STUDENT_ID, studentId)
        startActivity(intent)
    }
}
