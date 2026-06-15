package com.example.moneyfy.ui

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.moneyfy.R
import com.example.moneyfy.data.*
import com.example.moneyfy.util.BudgetUtils
import com.example.moneyfy.util.UserSession
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlinx.coroutines.launch
import java.text.NumberFormat
import java.util.Locale

class DashboardActivity : AppCompatActivity() {
    private lateinit var db: AppDatabase
    private lateinit var total: TextView
    private lateinit var progress: ProgressBar
    private lateinit var budgetStatus: TextView
    private lateinit var badge: TextView
    private lateinit var tip: TextView
    private var userId: Int = -1

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        setContentView(R.layout.activity_dashboard)

        userId = UserSession.userId(this)
        if (userId == -1) {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
            return
        }

        db = AppDatabase.get(this)
        total = findViewById(R.id.tvTotal)
        progress = findViewById(R.id.progressBudget)
        budgetStatus = findViewById(R.id.tvBudgetStatus)
        badge = findViewById(R.id.tvBadge)
        tip = findViewById(R.id.tvTip)
        seedCats()

        findViewById<FloatingActionButton>(R.id.fabAdd).setOnClickListener { startActivity(Intent(this, AddExpenseActivity::class.java)) }
        findViewById<Button>(R.id.btnCategories).setOnClickListener { startActivity(Intent(this, CategoryActivity::class.java)) }
        findViewById<Button>(R.id.btnExpenses).setOnClickListener { startActivity(Intent(this, ExpenseListActivity::class.java)) }
        findViewById<Button>(R.id.btnBudget).setOnClickListener { startActivity(Intent(this, BudgetGoalActivity::class.java)) }
        findViewById<Button>(R.id.btnReports).setOnClickListener { startActivity(Intent(this, ReportActivity::class.java)) }
    }

    override fun onResume() {
        super.onResume()
        lifecycleScope.launch {
            val f = NumberFormat.getCurrencyInstance(Locale("en", "ZA"))
            val allExpenses = db.expenseDao().getAll(userId)
            val spent = db.expenseDao().total(userId) ?: 0.0
            val goal = db.budgetDao().latest(userId)
            val min = goal?.minGoal ?: 0.0
            val max = goal?.maxGoal ?: 0.0
            total.text = f.format(spent)
            progress.progress = BudgetUtils.progressPercent(spent, max)
            budgetStatus.text = BudgetUtils.budgetMessage(spent, min, max)
            badge.text = BudgetUtils.badgeFor(spent, max, allExpenses.size)
            tip.text = BudgetUtils.spendingTip(spent, max)
        }
    }

    private fun seedCats() {
        lifecycleScope.launch {
            if (db.categoryDao().count(userId) == 0) {
                listOf("Food" to "🍔", "Transport" to "🚗", "Shopping" to "🛍️", "Bills" to "🧾", "Health" to "💊", "Fun" to "🎮")
                    .forEach { db.categoryDao().insert(Category(userId = userId, name = it.first, icon = it.second)) }
            }
        }
    }
}
