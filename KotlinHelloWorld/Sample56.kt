fun main(args: Array<String>) {
    val numbers=hashSetOf<Int>(3,7,5,0,7)
    val hollowNumbers=hashSetOf<Int?>()
    println("numbers: $numbers")
    println("hollowNumbers: $hollowNumbers")
    numbers.add(42)
    println("numbers: $numbers")
    val newNumbers=hashSetOf<Int>(459,557,355,227,228)
    println("newNumbers: $newNumbers")
}