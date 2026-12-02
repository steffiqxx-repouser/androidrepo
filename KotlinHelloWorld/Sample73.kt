fun main(){
    println("Enter the number of meals you want to order:")
    val input= readlnOrNull()
    if(input!=null){
        val number=input.toIntOrNull()
        if(number!=null){
            when {
              number>=1&& number<3 -> println("Increase this amount of meals: ${3-number}")
                number==3 -> println("recommended meals amount are entered")
                
                number>3 -> println("Decrease this amount of meals: ${number - 3}")
                else-> println("kindly enter the recommended meals amount")
            }
        }else{
            println("Invalid input. Please enter a valid number.")
        }
}
}