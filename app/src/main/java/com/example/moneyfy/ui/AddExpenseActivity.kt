package com.example.moneyfy.ui

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.moneyfy.R
import com.example.moneyfy.data.AppDatabase
import com.example.moneyfy.data.Category
import com.example.moneyfy.data.Expense
import com.example.moneyfy.util.UserSession
import kotlinx.coroutines.launch
import java.util.Calendar

class AddExpenseActivity : AppCompatActivity() {
    private lateinit var db: AppDatabase
    private lateinit var amount: EditText
    private lateinit var desc: EditText
    private lateinit var spin: Spinner
    private lateinit var img: ImageView

    private var cats = listOf<Category>()
    private var date = ""
    private var start = ""
    private var end = ""
    private var uri: Uri? = null
    private var userId: Int = -1

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        setContentView(R.layout.activity_add_expense)

        userId = UserSession.userId(this)
        if (userId == -1) { finish(); return }

        db = AppDatabase.get(this)
        amount = findViewById(R.id.etAmount)
        desc = findViewById(R.id.etDescription)
        spin = findViewById(R.id.spinnerCategory)
        img = findViewById(R.id.imgPreview)

        loadCats()

        findViewById<Button>(R.id.btnDate).setOnClickListener { pickDate(it as Button) }
        findViewById<Button>(R.id.btnStart).setOnClickListener { pickTime(it as Button, true) }
        findViewById<Button>(R.id.btnEnd).setOnClickListener { pickTime(it as Button, false) }
        findViewById<Button>(R.id.btnImage).setOnClickListener { openImagePicker() }
        findViewById<Button>(R.id.btnSave).setOnClickListener { save() }
    }

    private fun loadCats() {
        lifecycleScope.launch {
            cats = db.categoryDao().getAll(userId)
            spin.adapter = ArrayAdapter(
                this@AddExpenseActivity,
                android.R.layout.simple_spinner_dropdown_item,
                cats.map { it.name }
            )
            if (cats.isEmpty()) {
                Toast.makeText(this@AddExpenseActivity, "Add category first", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun openImagePicker() {
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
            type = "image/*"
            addCategory(Intent.CATEGORY_OPENABLE)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            addFlags(Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION)
        }
        startActivityForResult(intent, 100)
    }

    private fun pickDate(btn: Button) {
        val c = Calendar.getInstance()
        DatePickerDialog(
            this,
            { _, y, m, d ->
                date = String.format("%04d-%02d-%02d", y, m + 1, d)
                btn.text = date
            },
            c.get(Calendar.YEAR),
            c.get(Calendar.MONTH),
            c.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun pickTime(btn: Button, isStart: Boolean) {
        val c = Calendar.getInstance()
        TimePickerDialog(
            this,
            { _, h, m ->
                val t = String.format("%02d:%02d", h, m)
                btn.text = t
                if (isStart) start = t else end = t
            },
            c.get(Calendar.HOUR_OF_DAY),
            c.get(Calendar.MINUTE),
            true
        ).show()
    }

    private fun save() {
        val a = amount.text.toString().trim()
        val d = desc.text.toString().trim()

        if (a.isEmpty()) {
            amount.error = "Enter amount"
            return
        }
        if (a.toDoubleOrNull() == null || a.toDouble() <= 0.0) {
            amount.error = "Enter a valid amount"
            return
        }
        if (d.isEmpty()) {
            desc.error = "Enter description"
            return
        }
        if (date.isEmpty() || start.isEmpty() || end.isEmpty()) {
            Toast.makeText(this, "Select date and times", Toast.LENGTH_SHORT).show()
            return
        }
        if (cats.isEmpty()) {
            Toast.makeText(this, "Add category first", Toast.LENGTH_SHORT).show()
            return
        }

        val cat = cats[spin.selectedItemPosition]
        lifecycleScope.launch {
            db.expenseDao().insert(
                Expense(
                    userId = userId,
                    amount = a.toDouble(),
                    date = date,
                    startTime = start,
                    endTime = end,
                    description = d,
                    categoryId = cat.id,
                    categoryName = "${cat.icon} ${cat.name}",
                    imageUri = uri?.toString()
                )
            )
            Toast.makeText(this@AddExpenseActivity, "Expense saved", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    override fun onActivityResult(r: Int, res: Int, data: Intent?) {
        super.onActivityResult(r, res, data)
        if (r == 100 && res == RESULT_OK) {
            uri = data?.data
            uri?.let {
                try {
                    contentResolver.takePersistableUriPermission(
                        it,
                        Intent.FLAG_GRANT_READ_URI_PERMISSION
                    )
                } catch (_: SecurityException) {
                    // Some devices do not return persistable permission. The app should continue without crashing.
                }
                img.setImageURI(it)
            }
        }
    }
}
