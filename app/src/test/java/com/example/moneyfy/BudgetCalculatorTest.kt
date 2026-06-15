package com.example.moneyfy

import com.example.moneyfy.util.BudgetUtils
import org.junit.Assert.assertEquals
import org.junit.Test

class BudgetCalculatorTest {
    @Test
    fun progressDoesNotGoOverHundred() {
        assertEquals(100, BudgetUtils.progressPercent(1200.0, 1000.0))
    }

    @Test
    fun progressCalculatesCorrectly() {
        assertEquals(50, BudgetUtils.progressPercent(500.0, 1000.0))
    }

    @Test
    fun withinBudgetMessageIsCorrect() {
        assertEquals(
            "Well done. You are spending within your budget range.",
            BudgetUtils.budgetMessage(700.0, 300.0, 1000.0)
        )
    }
}
