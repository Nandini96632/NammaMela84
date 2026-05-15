package com.example.nammamela

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class FanWallActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fan_wall)

        val edt = findViewById<EditText>(R.id.edtComment)
        val txt = findViewById<TextView>(R.id.txtWall)

        val wall = StringBuilder()

        findViewById<Button>(R.id.btnPost).setOnClickListener {
            wall.append("⭐ ").append(edt.text.toString()).append("\n")
            txt.text = wall.toString()
            edt.text.clear()
        }
    }
}