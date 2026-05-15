package com.example.nammamela

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class PaymentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)

        val name = findViewById<EditText>(R.id.edtName)
        val mobile = findViewById<EditText>(R.id.edtMobile)

        val seats = intent.getStringExtra("seats") ?: ""
        val amount = intent.getIntExtra("amount", 0)

        findViewById<Button>(R.id.btnPayNow).setOnClickListener {

            val intent = Intent(this, ReceiptActivity::class.java)
            intent.putExtra("name", name.text.toString())
            intent.putExtra("mobile", mobile.text.toString())
            intent.putExtra("seats", seats)
            intent.putExtra("amount", amount)

            startActivity(intent)
        }
    }
}