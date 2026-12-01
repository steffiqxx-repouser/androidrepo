fun main(){
    var acceptedColors= hashSetOf<String>("white","black","red")
    val mycolors= hashSetOf<String>("red","black","green")
    acceptedColors.retainAll(mycolors)
    println("acceptedColors: $acceptedColors")
    acceptedColors=hashSetOf<String>("white","black","grey")
    acceptedColors.add("red")
    acceptedColors.retainAll(mycolors)
    println("acceptedColors: $acceptedColors")
}