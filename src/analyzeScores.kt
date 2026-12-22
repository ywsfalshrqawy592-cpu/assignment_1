fun analyzeScores(scores: IntArray) {
    if (scores.isEmpty()) return

    val average = scores.average()

    var aboveAverage = 0
    var belowAverage = 0
    var equalAverage = 0

    for (score in scores) {
        when {
            score > average -> aboveAverage++
            score < average -> belowAverage++
            else -> equalAverage++
        }
    }

    println("Above average: $aboveAverage")
    println("Below average: $belowAverage")
    println("Equal average: $equalAverage")
}
