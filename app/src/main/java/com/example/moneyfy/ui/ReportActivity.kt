package com.example.moneyfy.ui

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.moneyfy.R
import com.example.moneyfy.adapter.ReportAdapter
import com.example.moneyfy.adapter.ReportItem
import com.example.moneyfy.data.AppDatabase
import com.example.moneyfy.util.BudgetUtils
import com.example.moneyfy.util.UserSession
import kotlinx.coroutines.launch
import java.text.NumberFormat
import java.util.Calendar
import java.util.Locale

class ReportActivity : AppCompatActivity() {
    private lateinit var db: AppDatabase
    private lateinit var rv: RecyclerView
    private lateinit var chart: BudgetBarChartView
    private lateinit var btnStart: Button
    private lateinit var btnEnd: Button
    private lateinit var summary: TextView
    private lateinit var progress: ProgressBar
    private lateinit var badge: TextView
    private lateinit var tip: TextView
    private var startDate = "2000-01-01"
    private var endDate = "2099-12-31"
    private var userId: Int = -1

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        setContentView(R.layout.activity_report)
        userId = UserSession.userId(this)
        if (userId == -1) { finish(); return }

        db = AppDatabase.get(this)
        rv = findViewById(R.id.rvReports)
        chart = findViewById(R.id.chartView)
        btnStart = findViewById(R.id.btnStartDate)
        btnEnd = findViewById(R.id.btnEndDate)
        summary = findViewById(R.id.tvReportSummary)
        progress = findViewById(R.id.progressReport)
        badge = findViewById(R.id.tvReportBadge)
        tip = findViewById(R.id.tvReportTip)
        rv.layoutManager = LinearLayoutManager(this)

        btnStart.setOnClickListener { pickDate(true) }
        btnEnd.setOnClickListener { pickDate(false) }
        findViewById<Button>(R.id.btnApplyFilter).setOnClickListener { loadReport() }
        loadReport()
    }

    private fun pickDate(isStart: Boolean) {
        val c = Calendar.getInstance()
        DatePickerDialog(this, { _, y, m, d ->
            val selected = String.format("%04d-%02d-%02d", y, m + 1, d)
            if (isStart) {
                startDate = selected
                btnStart.text = selected
            } else {
                endDate = selected
                btnEnd.text = selected
            }
        }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show()
    }

    private fun loadReport() {
        lifecycleScope.launch {
            val expenses = db.expenseDao().byDate(userId, startDate, endDate)
            val goal = db.budgetDao().latest(userId)
            val total = expenses.sumOf { it.amount }
            val grouped = expenses.groupBy { it.categoryName }
                .map { ReportItem(it.key, it.value.sumOf { expense -> expense.amount }) }
                .sortedByDescending { it.total }

            rv.adapter = ReportAdapter(grouped)
            chart.setData(grouped.map { it.name }, grouped.map { it.total }, goal?.minGoal ?: 0.0, goal?.maxGoal ?: 0.0)

            val f = NumberFormat.getCurrencyInstance(Locale("en", "ZA"))
            summary.text = "Selected period total: ${f.format(total)}"
            progress.progress = BudgetUtils.progressPercent(total, goal?.maxGoal ?: 0.0)
            badge.text = BudgetUtils.badgeFor(total, goal?.maxGoal ?: 0.0, expenses.size)
            tip.text = BudgetUtils.spendingTip(total, goal?.maxGoal ?: 0.0)
        }
    }
}
