package com.example.juegotrivia

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var edtPlayerName: EditText
    private lateinit var btnStart: Button
    private lateinit var btnRanking: Button
    private lateinit var btnDeveloper: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        edtPlayerName = findViewById(R.id.edtPlayerName)
        btnStart = findViewById(R.id.btnStart)
        btnRanking = findViewById(R.id.btnRanking)
        btnDeveloper = findViewById(R.id.btnDeveloper)

        btnStart.setOnClickListener {
            val playerName = edtPlayerName.text.toString().trim()

            if (playerName.isEmpty()) {
                Toast.makeText(this, "Ingresa tu nombre para comenzar", Toast.LENGTH_SHORT).show()
            } else {
                val intent = Intent(this, GameActivity::class.java)
                intent.putExtra("playerName", playerName)
                startActivity(intent)
            }
        }

        btnRanking.setOnClickListener {
            val intent = Intent(this, RankingActivity::class.java)
            startActivity(intent)
        }

        btnDeveloper.setOnClickListener {
            val intent = Intent(this, DeveloperActivity::class.java)
            startActivity(intent)
        }
    }
}