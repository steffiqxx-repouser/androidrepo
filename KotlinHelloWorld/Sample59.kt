fun main(){
    var colors=arrayListOf<String>("red","green","blue","yellow")
    println("colors: $colors")
    var noColors=arrayListOf<String>()
    println("noColors: $noColors")
    colors.add("orange")
    println("colors: $colors")
    var moreColors=arrayListOf<String>("pink","teal")
    colors.addAll(moreColors)
    colors.remove("red")
    colors.removeAll(moreColors)
    colors.removeAt(1)
    println("colors: $colors")
}