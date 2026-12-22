fun reverseArray(numbers: IntArray) {

    for (i in numbers.size - 1 downTo 0) {
        print("${numbers[i]} ")
    }

    println()
}
