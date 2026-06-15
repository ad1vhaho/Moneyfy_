package com.example.moneyfy.ui

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.moneyfy.R
import com.example.moneyfy.data.AppDatabase
import com.example.moneyfy.util.UserSession
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {
    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        setContentView(R.layout.activity_login)

        val db = AppDatabase.get(this)
        val u = findViewById<EditText>(R.id.etUsername)
        val p = findViewById<EditText>(R.id.etPassword)

        findViewById<TextView>(R.id.tvSignup).setOnClickListener {
            startActivity(Intent(this, SignUpActivity::class.java))
        }

        findViewById<Button>(R.id.btnLogin).setOnClickListener {
            val user = u.text.toString().trim()
            val pass = p.text.toString().trim()

            if (user.isEmpty()) { u.error = "Enter username"; return@setOnClickListener }
            if (pass.isEmpty()) { p.error = "Enter password"; return@setOnClickListener }

            lifecycleScope.launch {
                val found = db.userDao().login(user, pass)
                if (found != null) {
                    UserSession.save(this@LoginActivity, found.id, found.fullName)
                    Toast.makeText(this@LoginActivity, "Login successful", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this@LoginActivity, DashboardActivity::class.java))
                    finish()
                } else {
                    Toast.makeText(this@LoginActivity, "Invalid details. Sign up first if you do not have an account.", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}
