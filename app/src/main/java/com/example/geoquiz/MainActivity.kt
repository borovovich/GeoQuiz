package com.example.geoquiz

import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup.LayoutParams
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var tvQuestionNumber: TextView
    private lateinit var tvQuestionText: TextView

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
            text = "Вопрос 1 из 7"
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
            text = "Текст вопроса"
        }
        rootLayout.addView(tvQuestionText)

        setContentView(rootLayout)
    }
}