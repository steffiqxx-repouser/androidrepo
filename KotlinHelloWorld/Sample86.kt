fun main(){
            val input = readlnOrNull()?.toIntOrNull()
            if (input == null || input < 0) {
                println("Invalid input. Please enter a valid number.")
                return
            }
            for(number in 1..input){
                if(number % 7 == 0){
                    println("The first number divisible by 7 is $number.")
                 //   break
                }
            }
            }