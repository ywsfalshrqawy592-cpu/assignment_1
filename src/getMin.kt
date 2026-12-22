fun getMin(numbers: IntArray): Int {
    var min = numbers[0]

    for (number in numbers) {
        if (number < min) {
            min = number
        }
    }

    return min
}
