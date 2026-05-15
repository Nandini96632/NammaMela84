package com.example.nammamela

import android.content.Intent
import android.content.SharedPreferences
import android.graphics.Color
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class SeatBookingActivity : AppCompatActivity() {

    private lateinit var prefs: SharedPreferences

    private val selectedSeats = HashSet<String>()
    private val bookedSeats = HashSet<String>()

    private var totalAmount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_seat_booking)

        // UI elements
        val imgPoster = findViewById<ImageView>(R.id.imgPoster)
        val imgActor = findViewById<ImageView>(R.id.imgActor)

        val txtActor = findViewById<TextView>(R.id.txtActor)
        val txtDuration = findViewById<TextView>(R.id.txtDuration)
        val txtVenue = findViewById<TextView>(R.id.txtVenue)
        val txtPrice = findViewById<TextView>(R.id.txtPrice)

        val grid = findViewById<GridLayout>(R.id.gridSeats)
        val btnPay = findViewById<Button>(R.id.btnPay)

        // Get data from ProgramActivity
        val actor = intent.getStringExtra("actor")
        val duration = intent.getStringExtra("duration")
        val venue = intent.getStringExtra("venue")

        val poster = intent.getIntExtra("poster", 0)
        val actorImage = intent.getIntExtra("actorImage", 0)

        // Set details
        txtActor.text = actor
        txtDuration.text = duration
        txtVenue.text = venue

        if (poster != 0) imgPoster.setImageResource(poster)
        if (actorImage != 0) imgActor.setImageResource(actorImage)

        // Load saved booked seats (IMPORTANT for permanent booking)
        prefs = getSharedPreferences("SEATS", MODE_PRIVATE)
        bookedSeats.addAll(
            prefs.getStringSet("bookedSeats", emptySet()) ?: emptySet()
        )

        // Seat layout
        val rows = arrayOf("A", "B", "C")

        for (r in rows) {
            for (i in 1..3) {

                val seat = "$r$i"
                val btn = Button(this)
                btn.text = seat

                // Already booked seats = RED & disabled
                if (bookedSeats.contains(seat)) {
                    btn.setBackgroundColor(Color.RED)
                    btn.isEnabled = false
                } else {
                    btn.setBackgroundColor(Color.WHITE)
                }

                btn.setOnClickListener {

                    if (selectedSeats.contains(seat)) {
                        selectedSeats.remove(seat)
                        btn.setBackgroundColor(Color.WHITE)
                    } else {
                        selectedSeats.add(seat)
                        btn.setBackgroundColor(Color.GREEN)
                    }

                    updatePrice(txtPrice)
                }

                grid.addView(btn)
            }
        }

        // Payment button
        btnPay.setOnClickListener {

            // Save seats permanently
            bookedSeats.addAll(selectedSeats)

            prefs.edit()
                .putStringSet("bookedSeats", bookedSeats)
                .apply()

            val intent = Intent(this, PaymentActivity::class.java)

            intent.putExtra("seats", selectedSeats.joinToString(","))
            intent.putExtra("amount", totalAmount)
            intent.putExtra("actor", actor)
            intent.putExtra("venue", venue)
            intent.putExtra("duration", duration)

            startActivity(intent)
        }
    }

    // PRICE CALCULATION
    private fun updatePrice(txtPrice: TextView) {

        totalAmount = 0

        for (seat in selectedSeats) {
            totalAmount += when (seat[0]) {
                'A' -> 1000
                'B' -> 500
                'C' -> 300
                else -> 0
            }
        }

        txtPrice.text = "Total: ₹$totalAmount"
    }
}