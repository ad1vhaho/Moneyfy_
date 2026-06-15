package com.example.moneyfy.ui

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.moneyfy.R
import com.example.moneyfy.adapter.CategoryAdapter
import com.example.moneyfy.data.*
import com.example.moneyfy.util.UserSession
import kotlinx.coroutines.launch

class CategoryActivity : AppCompatActivity() {
    private lateinit var db: AppDatabase
    private lateinit var rv: RecyclerView
    private var userId: Int = -1

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        setContentView(R.layout.activity_category)

        userId = UserSession.userId(this)
        if (userId == -1) { finish(); return }

        db = AppDatabase.get(this)
        rv = findViewById(R.id.rvCategories)
        rv.layoutManager = LinearLayoutManager(this)
        val et = findViewById<EditText>(R.id.etCategory)

        findViewById<Button>(R.id.btnAdd).setOnClickListener {
            val name = et.text.toString().trim()
            if (name.isEmpty()) { et.error = "Enter category"; return@setOnClickListener }
            lifecycleScope.launch {
                db.categoryDao().insert(Category(userId = userId, name = name, icon = "💳"))
                et.text.clear()
                load()
            }
        }
        load()
    }

    private fun load() {
        lifecycleScope.launch {
            rv.adapter = CategoryAdapter(db.categoryDao().getAll(userId))
        }
    }
}
