fun getSecondSmallest(numbers: IntArray): Int {
    var smallest: Int? = null
    var secondSmallest: Int? = null

    for (number in numbers) {

        if (smallest == null || number < smallest!!) {
            secondSmallest = smallest
            smallest = number
        } else if (number != smallest &&
            (secondSmallest == null || number < secondSmallest!!)
        ) {
            secondSmallest = number
        }
    }

    return secondSmallest
        ?: throw IllegalArgumentException("Array must contain at least two distinct numbers")
}
