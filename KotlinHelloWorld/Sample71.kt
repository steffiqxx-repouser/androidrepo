fun main(){
    var sum=0
    for(i in 1..100){
        sum += i
        println("Current value of i: $i")
    }
    println("Sum of numbers from 1 to 100: $sum")
}