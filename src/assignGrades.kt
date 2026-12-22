fun assignGrades(scores: IntArray) {
    if (scores.isEmpty()) return

    val bestScore = scores.maxOrNull()!!

    for (i in scores.indices) {
        val score = scores[i]

        val grade = when {
            score >= bestScore - 10 -> "A"
            score >= bestScore - 20 -> "B"
            score >= bestScore - 30 -> "C"
            score >= bestScore - 40 -> "D"
            else -> "F"
        }

        println("Student ${i + 1} score is $score and grade is $grade")
    }
}
