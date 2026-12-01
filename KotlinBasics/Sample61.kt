fun main(){
    var numbers= setOf<Int>(3,6,4,2,4,7)
    
    println("numbers: $numbers")
    println(numbers.size)
    println("numbers.contains(4): ${numbers.contains(4)}")
    println("numbers.contains(5): ${numbers.contains(5)}")
    
    println("numbers.first(): ${numbers.first()}")
    println("numbers.last(): ${numbers.last()}")
    println("numbers.elementAt(0): ${numbers.elementAt(0)}")
    println(numbers.contains(4) && numbers.contains(5))
    // Sets don't support indexing, so we can't directly access elements by index
    // Instead, we can convert the set to a list or use other set operations
   // val numbersList = numbers.toList()
    // println("numbers[0]: ${numbersList[0]}")
    // println("numbers[1]: ${numbersList[1]}")
    // println("numbers[2]: ${numbersList[2]}")
    //numbers.getOrNull(1)?.let { println("numbers[1]: $it") } ?: println("numbers[1]: null")
    println("size of numbers: ${numbers.size}")
    println(numbers.isEmpty())
    println(setOf<Int>().isEmpty())
}