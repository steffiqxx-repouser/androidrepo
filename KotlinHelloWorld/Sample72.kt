fun main(){
    val customers = hashMapOf(Pair("Alice", 4), Pair("Judy", 8), Pair("Anna",6))
    for((name, pair) in customers){
        println("Customer name: $name, Pair: $pair")
    }
}