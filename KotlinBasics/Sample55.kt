fun main(){
    val input = readlnOrNull()?.toIntOrNull()
    try{
    if (input == null) {
        println("Please enter a valid whole number.")
       // var input=1
        //var price=input*29.99
        return
    }
    val product5=input*5
    println("product5: $product5")
    }catch (e:Exception){
        println("Please enter a valid whole number.")
    }
}