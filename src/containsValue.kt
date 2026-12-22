fun containsValue(numbers: IntArray, target: Int) {

    for (number in numbers) {
        if (number == target) {
            println("Yes")
            return
        }
    }

    println("No")
}
