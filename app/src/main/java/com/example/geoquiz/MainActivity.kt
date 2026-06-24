package com.example.geoquiz

import android.app.AlertDialog
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup.LayoutParams
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var tvQuestionNumber: TextView
    private lateinit var tvQuestionText: TextView
    private lateinit var buttonsContainer: LinearLayout

    private val questions = arrayOf(
        "Canberra is the capital of Australia.",
        "The Pacific Ocean is larger than the Atlantic Ocean.",
        "The Suez Canal connects the Red Sea and the Indian Ocean.",
        "The source of the Nile River is in Egypt.",
        "The Amazon River is the longest river in the Americas.",
        "Lake Baikal is the world's oldest and deepest freshwater lake.",
        "The Amazon River is longer than the Nile."
    )

    private val answers = arrayOf(
        true, true, true, false, false, true, true
    )

    private var currentIndex = 0
    private val totalQuestions = questions.size
    private var correctCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val rootLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
        }

        tvQuestionNumber = TextView(this).apply {
            textSize = 18f
            setPadding(0, 0, 0, 16)
        }
        rootLayout.addView(tvQuestionNumber)

        tvQuestionText = TextView(this).apply {
            textSize = 22f
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, 32)
            layoutParams = LinearLayout.LayoutParams(
                LayoutParams.MATCH_PARENT,
                LayoutParams.WRAP_CONTENT
            )
        }
        rootLayout.addView(tvQuestionText)

        buttonsContainer = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            layoutParams = LinearLayout.LayoutParams(
                LayoutParams.MATCH_PARENT,
                LayoutParams.WRAP_CONTENT
            ).apply { bottomMargin = 16 }
        }
        rootLayout.addView(buttonsContainer)

        setContentView(rootLayout)
        updateQuestion()
    }

    private fun updateQuestion() {
        tvQuestionNumber.text = "Вопрос ${currentIndex + 1} из $totalQuestions"
        tvQuestionText.text = questions[currentIndex]

        buttonsContainer.removeAllViews()
        addTrueFalseButtons()
    }

    private fun addTrueFalseButtons() {
        val btnTrue = Button(this).apply {
            text = "True"
            layoutParams = LinearLayout.LayoutParams(0, LayoutParams.WRAP_CONTENT, 1f)
            setOnClickListener { checkAnswer(true) }
        }
        buttonsContainer.addView(btnTrue)

        val btnFalse = Button(this).apply {
            text = "False"
            layoutParams = LinearLayout.LayoutParams(0, LayoutParams.WRAP_CONTENT, 1f)
            setOnClickListener { checkAnswer(false) }
        }
        buttonsContainer.addView(btnFalse)
    }

    private fun checkAnswer(userAnswer: Boolean) {
        val isCorrect = (userAnswer == answers[currentIndex])
        if (isCorrect) {
            correctCount++
            Toast.makeText(this, "Correct!", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "Incorrect", Toast.LENGTH_SHORT).show()
        }

        buttonsContainer.removeAllViews()

        if (currentIndex < totalQuestions - 1) {
            addNextButton()
        } else {
            showResultDialog()
        }
    }

    private fun addNextButton() {
        val btnNext = Button(this).apply {
            text = "Next"
            layoutParams = LinearLayout.LayoutParams(
                LayoutParams.WRAP_CONTENT,
                LayoutParams.WRAP_CONTENT
            )
            setOnClickListener {
                currentIndex++
                updateQuestion()
            }
        }
        buttonsContainer.addView(btnNext)
    }

    private fun showResultDialog() {
        AlertDialog.Builder(this)
            .setTitle("Result")
            .setMessage("You answered correctly on $correctCount out of $totalQuestions questions.")
            .setPositiveButton("OK") { _, _ ->
                finish()
            }
            .setCancelable(false)
            .show()
    }
}