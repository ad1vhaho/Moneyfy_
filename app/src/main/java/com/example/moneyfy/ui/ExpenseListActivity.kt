package com.example.moneyfy.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.moneyfy.R
import com.example.moneyfy.adapter.ExpenseAdapter
import com.example.moneyfy.data.AppDatabase
import com.example.moneyfy.util.UserSession
import kotlinx.coroutines.launch

class ExpenseListActivity : AppCompatActivity() {
    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        setContentView(R.layout.activity_expense_list)

        val userId = UserSession.userId(this)
        if (userId == -1) { finish(); return }

        val rv = findViewById<RecyclerView>(R.id.rvExpenses)
        rv.layoutManager = LinearLayoutManager(this)
        val db = AppDatabase.get(this)

        lifecycleScope.launch {
            rv.adapter = ExpenseAdapter(db.expenseDao().getAll(userId))
        }
    }
}
