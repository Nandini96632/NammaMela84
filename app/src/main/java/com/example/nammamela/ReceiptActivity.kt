package com.example.nammamela

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ReceiptActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_receipt)

        val txt = findViewById<TextView>(R.id.txtReceipt)

        val name = intent.getStringExtra("name") ?: ""
        val mobile = intent.getStringExtra("mobile") ?: ""
        val seats = intent.getStringExtra("seats") ?: ""
        val amount = intent.getIntExtra("amount", 0)

        txt.text =
            "Name: $name\nMobile: $mobile\nSeats: $seats\nAmount: ₹$amount"

        findViewById<Button>(R.id.btnFanWall).setOnClickListener {
            startActivity(Intent(this, FanWallActivity::class.java))
        }
    }
}