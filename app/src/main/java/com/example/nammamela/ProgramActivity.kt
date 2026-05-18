package com.example.nammamela

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProgramActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_program)

        val imgPoster = findViewById<ImageView>(R.id.imgPoster)
        val txtProgram = findViewById<TextView>(R.id.txtProgram)
        val txtActor = findViewById<TextView>(R.id.txtActor)
        val txtVenue = findViewById<TextView>(R.id.txtVenue)
        val txtPlace = findViewById<TextView>(R.id.txtPlace)
        val txtDuration = findViewById<TextView>(R.id.txtDuration)

        val btnComedy = findViewById<Button>(R.id.btnComedy)
        val btnDance = findViewById<Button>(R.id.btnDance)
        val btnMusic = findViewById<Button>(R.id.btnMusic)

        val btnBookSeat = findViewById<Button>(R.id.btnBookSeat)

        var selectedProgram = "Comedy Show"

        // DEFAULT
        imgPoster.setImageResource(R.drawable.comedy_poster)
        txtProgram.text = "Comedy Show"
        txtActor.text = "Actor : Kapil Sharma"
        txtVenue.text = "Venue : Town Hall"
        txtPlace.text = "Place : Bangalore"
        txtDuration.text = "Duration : 2 Hours"

        btnComedy.setOnClickListener {

            selectedProgram = "Comedy Show"

            imgPoster.setImageResource(R.drawable.comedy_poster)
            txtProgram.text = "Comedy Show"
            txtActor.text = "Actor : Kapil Sharma"
            txtVenue.text = "Venue : Town Hall"
            txtPlace.text = "Place : Bangalore"
            txtDuration.text = "Duration : 2 Hours"
        }

        btnDance.setOnClickListener {

            selectedProgram = "Dance Show"

            imgPoster.setImageResource(R.drawable.dance_poster)
            txtProgram.text = "Dance Show"
            txtActor.text = "Actor : Neha"
            txtVenue.text = "Venue : Palace Ground"
            txtPlace.text = "Place : Mysore"
            txtDuration.text = "Duration : 3 Hours"
        }

        btnMusic.setOnClickListener {

            selectedProgram = "Music Concert"

            imgPoster.setImageResource(R.drawable.music_poster)
            txtProgram.text = "Music Concert"
            txtActor.text = "Singer : Shreya"
            txtVenue.text = "Venue : Open Theatre"
            txtPlace.text = "Place : Chennai"
            txtDuration.text = "Duration : 4 Hours"
        }

        btnBookSeat.setOnClickListener {

            val intent = Intent(this, SeatBookingActivity::class.java)
            intent.putExtra("PROGRAM_NAME", selectedProgram)
            startActivity(intent)

        }
    }
}