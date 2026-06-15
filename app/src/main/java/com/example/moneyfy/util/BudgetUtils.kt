package com.example.moneyfy.util

object BudgetUtils {
    fun progressPercent(totalSpent: Double, maxGoal: Double): Int {
        if (maxGoal <= 0.0) return 0
        return ((totalSpent / maxGoal) * 100).toInt().coerceIn(0, 100)
    }

    fun budgetMessage(totalSpent: Double, minGoal: Double, maxGoal: Double): String {
        return when {
            maxGoal <= 0.0 -> "Set your monthly budget goals to start tracking."
            totalSpent < minGoal -> "Great start. You are still below your minimum spending goal."
            totalSpent <= maxGoal -> "Well done. You are spending within your budget range."
            else -> "Warning. You have spent more than your maximum goal."
        }
    }

    fun badgeFor(totalSpent: Double, maxGoal: Double, expenseCount: Int): String {
        return when {
            expenseCount >= 10 && maxGoal > 0.0 && totalSpent <= maxGoal -> "🏆 Budget Master Badge"
            expenseCount >= 5 -> "⭐ Consistent Logger Badge"
            maxGoal > 0.0 && totalSpent <= maxGoal -> "🥉 Budget Starter Badge"
            else -> "🔒 Add more expenses to unlock badges"
        }
    }

    fun spendingTip(totalSpent: Double, maxGoal: Double): String {
        return when {
            maxGoal <= 0.0 -> "Tip: Set a maximum goal before adding many expenses."
            totalSpent > maxGoal -> "Tip: Review your biggest category and reduce one non-essential expense."
            totalSpent > maxGoal * 0.8 -> "Tip: You are close to your maximum goal. Try a no-spend day."
            else -> "Tip: Keep logging expenses daily so your budget stays accurate."
        }
    }
}
