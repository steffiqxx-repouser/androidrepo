fun main(){
    val numbers=hashSetOf<Int>(3,4,75,83,56,64)
    val newNumbers=setOf<Int>(83,345,56)
    numbers.intersect(newNumbers).forEach { println(it) }
    
    val numbers1=hashSetOf<Int>(2,3,5,7,9,11,13,15,17,19,21,23,25,27,29,31,33,35,37,39)
    println("is 21 a prime number: ${numbers1.contains(21)}")
}