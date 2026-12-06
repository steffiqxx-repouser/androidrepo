class Animal{
    var topSpeed: Int = 727
    fun run() {
        println("Top speed: $topSpeed")
    }
}
fun main() {
    val animal = Animal()
    animal.run()
}