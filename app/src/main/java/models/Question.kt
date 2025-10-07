package models

data class Question(
    val id: Int,
    val text: String,
    val optionA: String,
    val optionB: String,
    val correctIsA: Boolean
)