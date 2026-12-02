fun main(){
    val guestList=mutableListOf("abc","def","ghi","jkl")
    var flag=false
    println("Enter the name of the guest:")
    val name= readlnOrNull()
     if(name!=null){
        for(i in guestList){
            if(i==name){
                flag=true
                break
            }
        }
        if(flag){
            println("Welcome to the guest list, $name!")
        }else{
            println("Sorry, $name is not on the guest list.")
        }
}
}