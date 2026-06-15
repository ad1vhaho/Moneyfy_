package com.example.moneyfy.ui
import android.content.Intent; import android.os.Bundle; import android.widget.Button; import androidx.appcompat.app.AppCompatActivity; import com.example.moneyfy.R
class WelcomeActivity:AppCompatActivity(){override fun onCreate(b:Bundle?){super.onCreate(b);setContentView(R.layout.activity_welcome);findViewById<Button>(R.id.btnLogin).setOnClickListener{startActivity(Intent(this,LoginActivity::class.java))};findViewById<Button>(R.id.btnSignup).setOnClickListener{startActivity(Intent(this,SignUpActivity::class.java))}}}
