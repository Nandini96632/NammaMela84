package com.example.nammamela

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class FanWallActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fanwall)

        val edtComment = findViewById<EditText>(R.id.edtComment)
        val txtWall = findViewById<TextView>(R.id.txtWall)

        val btnPost = findViewById<Button>(R.id.btnPost)
        val btnDelete = findViewById<Button>(R.id.btnDelete)

        btnPost.setOnClickListener {

            val comment = edtComment.text.toString()

            if (comment.isNotEmpty()) {

                txtWall.append("\n⭐ $comment")

                edtComment.text.clear()

            } else {

                Toast.makeText(
                    this,
                    "Enter comment",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        btnDelete.setOnClickListener {

            txtWall.text = ""

            Toast.makeText(
                this,
                "Comments Deleted",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}