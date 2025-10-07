package ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.unknownafricanhistory.R
import com.example.unknownafricanhistory.models.Question
import kotlinx.android.synthetic.main.activity_review.*

class ReviewActivity : AppCompatActivity() {

    private val questions: List<Question> by lazy { loadQuestions() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_review)

        rvReview.layoutManager = LinearLayoutManager(this)
        rvReview.adapter = ReviewAdapter(questions)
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