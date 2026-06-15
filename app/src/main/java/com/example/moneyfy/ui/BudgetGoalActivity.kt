package com.example.moneyfy.ui

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.moneyfy.R
import com.example.moneyfy.data.AppDatabase
import com.example.moneyfy.data.BudgetGoal
import com.example.moneyfy.util.UserSession
import kotlinx.coroutines.launch

class BudgetGoalActivity : AppCompatActivity() {
    private var min = 0
    private var max = 0

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        setContentView(R.layout.activity_budget_goal)

        val userId = UserSession.userId(this)
        if (userId == -1) { finish(); return }

        val db = AppDatabase.get(this)
        val tvMin = findViewById<TextView>(R.id.tvMin)
        val tvMax = findViewById<TextView>(R.id.tvMax)

        findViewById<SeekBar>(R.id.seekMin).setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(s: SeekBar?, p: Int, f: Boolean) {
                min = p
                tvMin.text = "Minimum: R$p"
            }
            override fun onStartTrackingTouch(s: SeekBar?) {}
            override fun onStopTrackingTouch(s: SeekBar?) {}
        })

        findViewById<SeekBar>(R.id.seekMax).setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(s: SeekBar?, p: Int, f: Boolean) {
                max = p
                tvMax.text = "Maximum: R$p"
            }
            override fun onStartTrackingTouch(s: SeekBar?) {}
            override fun onStopTrackingTouch(s: SeekBar?) {}
        })

        findViewById<Button>(R.id.btnSave).setOnClickListener {
            if (max <= min) {
                Toast.makeText(this, "Maximum must be more than minimum", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            lifecycleScope.launch {
                db.budgetDao().insert(
                    BudgetGoal(userId = userId, minGoal = min.toDouble(), maxGoal = max.toDouble(), month = "Current Month")
                )
                Toast.makeText(this@BudgetGoalActivity, "Saved", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}
