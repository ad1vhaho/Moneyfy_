package com.example.moneyfy.ui

import android.content.Context
import android.graphics.*
import android.util.AttributeSet
import android.view.View
import kotlin.math.max

class BudgetBarChartView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : View(context, attrs) {

    private var labels: List<String> = emptyList()
    private var values: List<Double> = emptyList()
    private var minGoal: Double = 0.0
    private var maxGoal: Double = 0.0

    private val barPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.rgb(76, 175, 80) }
    private val maxLinePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.rgb(229, 57, 53); strokeWidth = 4f }
    private val minLinePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.rgb(251, 140, 0); strokeWidth = 4f }
    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.rgb(40, 40, 40); textSize = 28f }
    private val axisPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.LTGRAY; strokeWidth = 2f }

    fun setData(newLabels: List<String>, newValues: List<Double>, min: Double, max: Double) {
        labels = newLabels
        values = newValues
        minGoal = min
        maxGoal = max
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val left = 70f
        val top = 40f
        val bottom = height - 80f
        val chartHeight = bottom - top
        val chartWidth = width - left - 30f

        canvas.drawLine(left, top, left, bottom, axisPaint)
        canvas.drawLine(left, bottom, width - 20f, bottom, axisPaint)

        if (values.isEmpty()) {
            canvas.drawText("No expenses for selected period", left + 20f, height / 2f, textPaint)
            return
        }

        val highest = max(values.maxOrNull() ?: 0.0, max(maxGoal, minGoal)).coerceAtLeast(1.0)
        val gap = 18f
        val barWidth = (chartWidth - gap * (values.size + 1)) / values.size

        values.forEachIndexed { index, value ->
            val barHeight = ((value / highest) * chartHeight).toFloat()
            val x = left + gap + index * (barWidth + gap)
            canvas.drawRoundRect(x, bottom - barHeight, x + barWidth, bottom, 14f, 14f, barPaint)
            canvas.drawText("R${value.toInt()}", x, bottom - barHeight - 10f, textPaint)
            canvas.save()
            canvas.rotate(-35f, x, bottom + 35f)
            canvas.drawText(labels[index].take(8), x, bottom + 35f, textPaint)
            canvas.restore()
        }

        fun drawGoalLine(goal: Double, label: String, paint: Paint) {
            if (goal <= 0.0) return
            val y = bottom - ((goal / highest) * chartHeight).toFloat()
            canvas.drawLine(left, y, width - 20f, y, paint)
            canvas.drawText(label, left + 10f, y - 8f, textPaint)
        }
        drawGoalLine(minGoal, "Min: R${minGoal.toInt()}", minLinePaint)
        drawGoalLine(maxGoal, "Max: R${maxGoal.toInt()}", maxLinePaint)
    }
}
