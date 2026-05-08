package com.example.juegotrivia

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class RankingActivity : AppCompatActivity() {

    private lateinit var txtScores: TextView
    private lateinit var btnBack: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ranking)

        txtScores = findViewById(R.id.txtScores)
        btnBack = findViewById(R.id.btnBack)

        showScores()

        btnBack.setOnClickListener {
            finish()
        }
    }

    private fun showScores() {
        val sharedPreferences = getSharedPreferences("ranking_data", MODE_PRIVATE)
        val savedScores = sharedPreferences.getStringSet("scores", emptySet()) ?: emptySet()

        if (savedScores.isEmpty()) {
            txtScores.text = "Todavía no hay puntuaciones registradas."
            return
        }

        val sortedScores = savedScores
            .mapNotNull {
                val parts = it.split("|")
                if (parts.size == 2) {
                    val name = parts[0]
                    val score = parts[1].toIntOrNull()
                    if (score != null) Pair(name, score) else null
                } else {
                    null
                }
            }
            .sortedByDescending { it.second }
            .take(5)

        val rankingText = StringBuilder()

        sortedScores.forEachIndexed { index, item ->
            val position = index + 1
            val name = item.first
            val score = item.second

            rankingText.append("$position. $name - $score puntos\n\n")
        }

        txtScores.text = rankingText.toString()
    }
}