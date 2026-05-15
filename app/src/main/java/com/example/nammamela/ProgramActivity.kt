package com.example.nammamela

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class ProgramActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_program)

        // 🎤 MUSIC - Shreya Ghoshal
        findViewById<Button>(R.id.btnMusic).setOnClickListener {
            val intent = Intent(this, SeatBookingActivity::class.java)

            intent.putExtra("event", "Music Night")
            intent.putExtra("actor", "Shreya Ghoshal")
            intent.putExtra("duration", "2 Hours")
            intent.putExtra("venue", "City Concert Hall")

            intent.putExtra("poster", R.drawable.music_poster)
            intent.putExtra("actorImage", R.drawable.shreya)

            startActivity(intent)
        }

        // 😂 COMEDY - Kapil Sharma
        findViewById<Button>(R.id.btnComedy).setOnClickListener {
            val intent = Intent(this, SeatBookingActivity::class.java)

            intent.putExtra("event", "Comedy Show")
            intent.putExtra("actor", "Kapil Sharma")
            intent.putExtra("duration", "1.5 Hours")
            intent.putExtra("venue", "Royal Auditorium")

            intent.putExtra("poster", R.drawable.comedy_poster)
            intent.putExtra("actorImage", R.drawable.kapil)

            startActivity(intent)
        }

        // 💃 DANCE - Neha Rao
        findViewById<Button>(R.id.btnDance).setOnClickListener {
            val intent = Intent(this, SeatBookingActivity::class.java)

            intent.putExtra("event", "Dance Fest")
            intent.putExtra("actor", "Neha Rao")
            intent.putExtra("duration", "3 Hours")
            intent.putExtra("venue", "Grand Stadium")

            intent.putExtra("poster", R.drawable.dance_poster)
            intent.putExtra("actorImage", R.drawable.neha)

            startActivity(intent)
        }
    }
}