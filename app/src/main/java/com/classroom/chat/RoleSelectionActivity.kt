package com.classroom.chat

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class RoleSelectionActivity : AppCompatActivity() {

    private lateinit var nameInput: TextInputEditText
    private lateinit var teacherButton: MaterialButton
    private lateinit var studentButton: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_role_selection)

        // Hide action bar for a cleaner look
        supportActionBar?.hide()

        initViews()
        setupClickListeners()
    }

    private fun initViews() {
        nameInput = findViewById(R.id.nameInput)
        teacherButton = findViewById(R.id.teacherButton)
        studentButton = findViewById(R.id.studentButton)
    }

    private fun setupClickListeners() {
        teacherButton.setOnClickListener {
            enterChat(isTeacher = true)
        }

        studentButton.setOnClickListener {
            enterChat(isTeacher = false)
        }
    }

    private fun enterChat(isTeacher: Boolean) {
        val name = nameInput.text.toString().trim()

        if (name.isEmpty()) {
            Toast.makeText(this, "이름을 입력해주세요", Toast.LENGTH_SHORT).show()
            return
        }

        // Start MainActivity with user info
        val intent = Intent(this, MainActivity::class.java).apply {
            putExtra("USER_NAME", name)
            putExtra("IS_TEACHER", isTeacher)
        }
        startActivity(intent)
    }
}
