package ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.unknownafricanhistory.R
import com.example.unknownafricanhistory.models.Question
import kotlinx.android.synthetic.main.activity_score.*

class ScoreActivity : AppCompatActivity() {

    private val questions: List<Question> by lazy { loadQuestions() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_score)

        val score = intent.getIntExtra("score", 0)
        val total = intent.getIntExtra("total", 0)

        tvScore.text = "$score / $total"
        tvPersonalized.text = feedbackFor(score, total)

        btnReview.setOnClickListener {
            val intent = Intent(this, ReviewActivity::class.java)
            startActivity(intent)
        }

        btnRestart.setOnClickListener {
            val intent = Intent(this, QuizActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun feedbackFor(score: Int, total: Int): String {
        val pct = if (total > 0) (score * 100) / total else 0
        return when {
            pct >= 80 -> "Great Job! You know a lot about Unknown African History."
            pct >= 50 -> "Nice work! A little more study will make you stronger."
            else -> "Keep Trying! Review the flashcards and try again."
        }
    }

    private fun loadQuestions(): List<Question> {
        return listOf() // Not used here but placeholder if review needs this source
    }
}