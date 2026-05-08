package com.example.juegotrivia

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class GameActivity : AppCompatActivity() {

    private lateinit var txtWelcome: TextView
    private lateinit var txtScore: TextView
    private lateinit var txtQuestionCounter: TextView
    private lateinit var txtQuestion: TextView
    private lateinit var txtFeedback: TextView

    private lateinit var btnOption1: Button
    private lateinit var btnOption2: Button
    private lateinit var btnOption3: Button
    private lateinit var btnOption4: Button
    private lateinit var btnNext: Button

    private lateinit var playerName: String

    private var currentQuestionIndex = 0
    private var score = 0
    private var answered = false

    private val questions = listOf(
        Question(
            text = "¿Quién es el protagonista de Jujutsu Kaisen?",
            options = listOf("Megumi Fushiguro", "Yuji Itadori", "Satoru Gojo", "Yuta Okkotsu"),
            correctAnswer = "Yuji Itadori"
        ),
        Question(
            text = "¿Cómo se llama el maestro de Yuji, Megumi y Nobara?",
            options = listOf("Kento Nanami", "Satoru Gojo", "Suguru Geto", "Ryomen Sukuna"),
            correctAnswer = "Satoru Gojo"
        ),
        Question(
            text = "¿Qué maldición vive dentro de Yuji Itadori?",
            options = listOf("Mahito", "Jogo", "Ryomen Sukuna", "Hanami"),
            correctAnswer = "Ryomen Sukuna"
        ),
        Question(
            text = "¿Qué personaje usa sombras para invocar shikigamis?",
            options = listOf("Megumi Fushiguro", "Toge Inumaki", "Panda", "Aoi Todo"),
            correctAnswer = "Megumi Fushiguro"
        ),
        Question(
            text = "¿Qué arma usa Nobara Kugisaki?",
            options = listOf("Espada", "Martillo y clavos", "Arco", "Lanza"),
            correctAnswer = "Martillo y clavos"
        ),
        Question(
            text = "¿Qué personaje es conocido por cubrirse los ojos?",
            options = listOf("Satoru Gojo", "Yuji Itadori", "Panda", "Mahito"),
            correctAnswer = "Satoru Gojo"
        ),
        Question(
            text = "¿Cuál es el nombre de la escuela donde estudian los hechiceros?",
            options = listOf("Tokyo Jujutsu High", "Academia Ninja", "U.A. High School", "Soul Society"),
            correctAnswer = "Tokyo Jujutsu High"
        ),
        Question(
            text = "¿Qué personaje suele hablar usando ingredientes de onigiri?",
            options = listOf("Toge Inumaki", "Megumi Fushiguro", "Kento Nanami", "Aoi Todo"),
            correctAnswer = "Toge Inumaki"
        ),
        Question(
            text = "¿Quién es compañera de Yuji y Megumi en primer año?",
            options = listOf("Maki Zenin", "Nobara Kugisaki", "Mei Mei", "Shoko Ieiri"),
            correctAnswer = "Nobara Kugisaki"
        ),
        Question(
            text = "¿De qué trata principalmente Jujutsu Kaisen?",
            options = listOf("Cocina", "Hechiceros y maldiciones", "Carreras de autos", "Deportes escolares"),
            correctAnswer = "Hechiceros y maldiciones"
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_game)

        txtWelcome = findViewById(R.id.txtWelcome)
        txtScore = findViewById(R.id.txtScore)
        txtQuestionCounter = findViewById(R.id.txtQuestionCounter)
        txtQuestion = findViewById(R.id.txtQuestion)
        txtFeedback = findViewById(R.id.txtFeedback)

        btnOption1 = findViewById(R.id.btnOption1)
        btnOption2 = findViewById(R.id.btnOption2)
        btnOption3 = findViewById(R.id.btnOption3)
        btnOption4 = findViewById(R.id.btnOption4)
        btnNext = findViewById(R.id.btnNext)

        removeButtonTints()

        playerName = intent.getStringExtra("playerName") ?: "Jugador"
        txtWelcome.text = "Bienvenid@, $playerName"

        btnOption1.setOnClickListener {
            checkAnswer(btnOption1)
        }

        btnOption2.setOnClickListener {
            checkAnswer(btnOption2)
        }

        btnOption3.setOnClickListener {
            checkAnswer(btnOption3)
        }

        btnOption4.setOnClickListener {
            checkAnswer(btnOption4)
        }

        btnNext.setOnClickListener {
            currentQuestionIndex++

            if (currentQuestionIndex < questions.size) {
                showQuestion()
            } else {
                goToResult()
            }
        }

        showQuestion()
    }

    private fun showQuestion() {
        answered = false
        txtFeedback.text = ""
        btnNext.visibility = View.GONE

        val question = questions[currentQuestionIndex]

        txtScore.text = "Puntaje: $score"
        txtQuestionCounter.text = "Pregunta ${currentQuestionIndex + 1}/${questions.size}"
        txtQuestion.text = question.text

        btnOption1.text = question.options[0]
        btnOption2.text = question.options[1]
        btnOption3.text = question.options[2]
        btnOption4.text = question.options[3]

        resetOptionBackgrounds()
        enableOptions(true)
    }

    private fun checkAnswer(selectedButton: Button) {
        if (answered) return

        answered = true

        val selectedAnswer = selectedButton.text.toString()
        val correctAnswer = questions[currentQuestionIndex].correctAnswer

        if (selectedAnswer == correctAnswer) {
            score++
            selectedButton.setBackgroundResource(R.drawable.bg_option_correct)
            txtFeedback.text = "¡Correcto!"
        } else {
            selectedButton.setBackgroundResource(R.drawable.bg_option_wrong)
            txtFeedback.text = "Incorrecto"

            val correctButton = getCorrectButton(correctAnswer)
            correctButton?.setBackgroundResource(R.drawable.bg_option_correct)
        }

        txtScore.text = "Puntaje: $score"
        enableOptions(false)
        btnNext.visibility = View.VISIBLE
    }

    private fun getCorrectButton(correctAnswer: String): Button? {
        return when (correctAnswer) {
            btnOption1.text.toString() -> btnOption1
            btnOption2.text.toString() -> btnOption2
            btnOption3.text.toString() -> btnOption3
            btnOption4.text.toString() -> btnOption4
            else -> null
        }
    }

    private fun resetOptionBackgrounds() {
        btnOption1.setBackgroundResource(R.drawable.bg_option_jjk)
        btnOption2.setBackgroundResource(R.drawable.bg_option_jjk)
        btnOption3.setBackgroundResource(R.drawable.bg_option_jjk)
        btnOption4.setBackgroundResource(R.drawable.bg_option_jjk)

        removeButtonTints()
    }

    private fun removeButtonTints() {
        btnOption1.backgroundTintList = null
        btnOption2.backgroundTintList = null
        btnOption3.backgroundTintList = null
        btnOption4.backgroundTintList = null
        btnNext.backgroundTintList = null
    }

    private fun enableOptions(enabled: Boolean) {
        btnOption1.isClickable = enabled
        btnOption2.isClickable = enabled
        btnOption3.isClickable = enabled
        btnOption4.isClickable = enabled
    }

    private fun goToResult() {
        val intent = Intent(this, ResultActivity::class.java)
        intent.putExtra("playerName", playerName)
        intent.putExtra("score", score)
        intent.putExtra("totalQuestions", questions.size)
        startActivity(intent)
        finish()
    }
}