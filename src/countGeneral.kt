fun countGeneral(numbers: IntArray) {

    val frequency = linkedMapOf<Int, Int>()

    for (number in numbers) {
        frequency[number] = (frequency[number] ?: 0) + 1
    }

    for ((number, count) in frequency) {
        println("$number->$count")
    }
}
