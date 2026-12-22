fun getDistinctNumbers(numbers: IntArray) {

    val distinctNumbers = mutableListOf<Int>()

    for (number in numbers) {
        if (number in distinctNumbers) {
            continue
        }
        else{
            distinctNumbers.add(number)
        }
    }

    println("The number of distinct numbers is ${distinctNumbers.size}")

    print("The distinct numbers are: ")

    for (number in distinctNumbers) {
        print("$number ")
    }

    println()
}
