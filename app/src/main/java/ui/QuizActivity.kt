package ui

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.unknownafricanhistory.R
import com.example.unknownafricanhistory.models.Question
import kotlinx.android.synthetic.main.activity_quiz.*

class QuizActivity : AppCompatActivity() {

    private val questions: List<Question> by lazy { loadQuestions() }
    private var currentIndex = 0
    private var score = 0
    private var answered = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        showQuestion()

        btnOptionA.setOnClickListener {
            if (!answered) handleAnswer(true)
        }
        btnOptionB.setOnClickListener {
            if (!answered) handleAnswer(false)
        }
        btnNext.setOnClickListener {
            currentIndex++
            if (currentIndex >= questions.size) {
                val intent = Intent(this, ScoreActivity::class.java)
                intent.putExtra("score", score)
                intent.putExtra("total", questions.size)
                startActivity(intent)
                finish()
            } else {
                showQuestion()
            }
        }
    }

    private fun showQuestion() {
        answered = false
        btnNext.isEnabled = false
        val q = questions[currentIndex]
        tvQuestionNumber.text = "Question ${currentIndex + 1} of ${questions.size}"
        tvQuestion.text = q.text
        btnOptionA.text = q.optionA
        btnOptionB.text = q.optionB
        tvFeedback.text = ""
        resetOptionStyles()
    }

    private fun handleAnswer(selectedIsA: Boolean) {
        answered = true
        btnNext.isEnabled = true
        val q = questions[currentIndex]
        val correct = q.correctIsA == selectedIsA
        if (correct) {
            score++
            tvFeedback.setTextColor(Color.parseColor("#007E33"))
            tvFeedback.text = "Correct!"
            highlightCorrect(selectedIsA)
        } else {
            tvFeedback.setTextColor(Color.parseColor("#D00000"))
            tvFeedback.text = "Incorrect. Correct answer: ${if (q.correctIsA) q.optionA else q.optionB}"
            highlightCorrect(q.correctIsA)
        }
    }

    private fun highlightCorrect(correctIsA: Boolean) {
        resetOptionStyles()
        if (correctIsA) {
            btnOptionA.setBackgroundColor(Color.parseColor("#C8E6C9"))
        } else {
            btnOptionB.setBackgroundColor(Color.parseColor("#C8E6C9"))
        }
    }

    private fun resetOptionStyles() {
        btnOptionA.setBackgroundColor(Color.parseColor("#FFFFFF"))
        btnOptionB.setBackgroundColor(Color.parseColor("#FFFFFF"))
    }

    private fun loadQuestions(): List<Question> {
        return listOf(
            Question(1, "Which ancient West African empire was known for its wealth in gold and its famous city of Timbuktu", "Mali Empire", "Kingdom of Kongo", true),
            Question(2, "Who was the female military leader and ruler of the Dahomey kingdom known for a female warrior corps", "Queen Amina", "Agojie Amazon Warriors", false),
            Question(3, "Which region is associated with the Great Zimbabwe complex", "Southern Africa", "North Africa", true),
            Question(4, "Which trading network connected West Africa to North Africa across the Sahara", "Trans-Saharan trade", "Silk Road", true),
            Question(5, "Which ancient civilization built rock-hewn churches in Lalibela", "Aksumite or Ethiopian tradition", "Benin Kingdom", true)
        )
    }
}