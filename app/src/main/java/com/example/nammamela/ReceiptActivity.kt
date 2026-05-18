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

        val txtReceipt = findViewById<TextView>(R.id.txtReceipt)
        val btnFanWall = findViewById<Button>(R.id.btnFanWall)

        val name = intent.getStringExtra("NAME")
        val mobile = intent.getStringExtra("MOBILE")
        val seats = intent.getStringExtra("SEATS")
        val amount = intent.getStringExtra("AMOUNT")

        txtReceipt.text =
            "Booking Successful\n\n" +
                    "Name : $name\n" +
                    "Mobile : $mobile\n" +
                    "Seats : $seats\n" +
                    "Amount : ₹$amount"

        btnFanWall.setOnClickListener {

            startActivity(
                Intent(this, FanWallActivity::class.java)
            )

        }
    }
}