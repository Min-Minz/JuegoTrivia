package com.example.juegotrivia

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {

    private lateinit var txtFinalTitle: TextView
    private lateinit var txtFinalScore: TextView
    private lateinit var txtFinalMessage: TextView
    private lateinit var btnViewRanking: Button
    private lateinit var btnPlayAgain: Button
    private lateinit var btnHome: Button

    private lateinit var playerName: String
    private var score = 0
    private var totalQuestions = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        txtFinalTitle = findViewById(R.id.txtFinalTitle)
        txtFinalScore = findViewById(R.id.txtFinalScore)
        txtFinalMessage = findViewById(R.id.txtFinalMessage)
        btnViewRanking = findViewById(R.id.btnViewRanking)
        btnPlayAgain = findViewById(R.id.btnPlayAgain)
        btnHome = findViewById(R.id.btnHome)

        playerName = intent.getStringExtra("playerName") ?: "Jugador"
        score = intent.getIntExtra("score", 0)
        totalQuestions = intent.getIntExtra("totalQuestions", 10)

        txtFinalTitle.text = "¡Juego terminado!"
        txtFinalScore.text = "$playerName, tu puntaje fue: $score/$totalQuestions"

        txtFinalMessage.text = when {
            score == totalQuestions -> "¡Increíble! Eres nivel hechicera especial."
            score >= 7 -> "¡Muy bien! Sabes bastante de Jujutsu Kaisen."
            score >= 4 -> "Buen intento. Vas por buen camino."
            else -> "Necesitas entrenar más en la escuela de hechicería."
        }

        saveScore(playerName, score)

        btnViewRanking.setOnClickListener {
            val intent = Intent(this, RankingActivity::class.java)
            startActivity(intent)
            finish()
        }

        btnPlayAgain.setOnClickListener {
            val intent = Intent(this, GameActivity::class.java)
            intent.putExtra("playerName", playerName)
            startActivity(intent)
            finish()
        }

        btnHome.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun saveScore(name: String, score: Int) {
        val sharedPreferences = getSharedPreferences("ranking_data", MODE_PRIVATE)
        val oldScores = sharedPreferences.getStringSet("scores", mutableSetOf()) ?: mutableSetOf()

        val updatedScores = oldScores.toMutableSet()
        updatedScores.add("$name|$score")

        val topScores = updatedScores
            .mapNotNull {
                val parts = it.split("|")
                if (parts.size == 2) {
                    val player = parts[0]
                    val points = parts[1].toIntOrNull()
                    if (points != null) "$player|$points" else null
                } else {
                    null
                }
            }
            .sortedByDescending {
                it.split("|")[1].toInt()
            }
            .take(5)
            .toSet()

        sharedPreferences.edit()
            .putStringSet("scores", topScores)
            .apply()
    }
}