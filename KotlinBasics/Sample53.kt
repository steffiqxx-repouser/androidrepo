fun main(){
    val input = readlnOrNull()?.toDoubleOrNull()
    if (input == null) {
        println("Please enter a valid number.")
        return
    }
   // input?.let {
        val result = (input * 7).toString()
        println("Result after 5% increase: $result")
   // }
}