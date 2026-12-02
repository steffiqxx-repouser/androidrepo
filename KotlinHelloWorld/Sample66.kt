fun main() {
    val animals = listOf("snakes", "zebra", "giraffe", "fish")
   // if (animals.isEmpty()) {
     //   println("All animals have been adopted")
   // } else {
        //  println("The list is not empty.")
        when {
            animals.size > 0 -> println("Animals are up for adoption.")
            // animals.size == 3 -> println("There are exactly 3 animals in the list.")
            else -> println("all animals have been adopted")
        }
    }
//}