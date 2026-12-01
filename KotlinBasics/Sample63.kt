fun main(){
    val drinks1=hashSetOf<String>("abc","def","ghi")
    val drinks21=hashSetOf<String>("jkl","mno","pqr")
    drinks1.intersect(drinks21).forEach { println(it) }
     println("drinks1: $drinks1")
    drinks1.retainAll(drinks21)
    println("drinks1: $drinks1")
}
