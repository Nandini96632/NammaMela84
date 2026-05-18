package com.example.nammamela

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SeatBookingActivity : AppCompatActivity() {

    private lateinit var selectedButton: Button
    private var selectedSeat = ""
    private var amount = 0

    companion object {
        val bookedSeats = mutableListOf<String>()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_seat_booking)

        val seats = listOf(
            findViewById<Button>(R.id.A1),
            findViewById<Button>(R.id.A2),
            findViewById<Button>(R.id.A3),

            findViewById<Button>(R.id.B1),
            findViewById<Button>(R.id.B2),
            findViewById<Button>(R.id.B3),

            findViewById<Button>(R.id.C1),
            findViewById<Button>(R.id.C2),
            findViewById<Button>(R.id.C3),

            findViewById<Button>(R.id.D1),
            findViewById<Button>(R.id.D2),
            findViewById<Button>(R.id.D3),

            findViewById<Button>(R.id.E1),
            findViewById<Button>(R.id.E2),
            findViewById<Button>(R.id.E3)
        )

        for (seat in seats) {

            if (bookedSeats.contains(seat.text.toString())) {

                seat.setBackgroundColor(Color.RED)
                seat.isEnabled = false
            }

            seat.setOnClickListener {

                selectedButton = seat
                selectedSeat = seat.text.toString()

                amount =
                    if (selectedSeat.startsWith("A") ||
                        selectedSeat.startsWith("B") ||
                        selectedSeat.startsWith("C")
                    ) {
                        1000
                    } else {
                        700
                    }

                seat.setBackgroundColor(Color.GREEN)

                Toast.makeText(
                    this,
                    "Selected Seat : $selectedSeat",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        val btnBook = findViewById<Button>(R.id.btnBook)

        btnBook.setOnClickListener {

            if (selectedSeat.isEmpty()) {

                Toast.makeText(
                    this,
                    "Select a seat",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                bookedSeats.add(selectedSeat)

                val intent =
                    Intent(this, PaymentActivity::class.java)

                intent.putExtra("SEATS", selectedSeat)
                intent.putExtra("AMOUNT", amount.toString())

                startActivity(intent)
            }
        }
    }
}