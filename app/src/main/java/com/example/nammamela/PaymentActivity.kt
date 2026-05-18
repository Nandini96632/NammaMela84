package com.example.nammamela

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class PaymentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)

        val edtName = findViewById<EditText>(R.id.edtName)
        val edtMobile = findViewById<EditText>(R.id.edtMobile)

        val txtSeats = findViewById<TextView>(R.id.txtSeats)
        val txtAmount = findViewById<TextView>(R.id.txtAmount)

        val btnPay = findViewById<Button>(R.id.btnPay)

        val seats = intent.getStringExtra("SEATS")
        val amount = intent.getStringExtra("AMOUNT")

        txtSeats.text = "Selected Seats: $seats"
        txtAmount.text = "Total Amount: ₹$amount"

        btnPay.setOnClickListener {

            val name = edtName.text.toString()
            val mobile = edtMobile.text.toString()

            if (name.isEmpty() || mobile.isEmpty()) {

                Toast.makeText(this, "Enter all details", Toast.LENGTH_SHORT).show()

            } else {

                val intent = Intent(this, ReceiptActivity::class.java)

                intent.putExtra("NAME", name)
                intent.putExtra("MOBILE", mobile)
                intent.putExtra("SEATS", seats)
                intent.putExtra("AMOUNT", amount)

                startActivity(intent)
            }
        }
    }
}