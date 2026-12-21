import java.util.ArrayList
import java.util.HashSet

fun populateArrayList(): ArrayList<Int> {
    val numbers = ArrayList<Int>()
    numbers.add(10)
    numbers.add(20)
    numbers.add(30)
    numbers.add(20)
    numbers.add(40)
    numbers.add(10)
    return numbers
}

fun writeNumbers(numbers: ArrayList<Int>): HashSet<Int> {
    val numberSet = HashSet<Int>()
    numberSet.addAll(numbers)
    return numberSet
}

fun main() {
    val numbers = populateArrayList()
    val numberSet = writeNumbers(numbers)

    println("ArrayList elements:")
    numbers.forEach { println(it) }

    println("HashSet elements:")
    numberSet.forEach { println(it) }
}