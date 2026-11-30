fun main(){
    var colors= listOf<String>("blue","yellow","red")
    
    println("colors: $colors")
    println("colors[0]: ${colors[0]}")
    println("colors[1]: ${colors[1]}")
    println("colors[2]: ${colors[2]}")
    colors.getOrNull(1)?.let { println("colors[1]: $it") } ?: println("colors[1]: null")
    println("size of colors: ${colors.size}")
}