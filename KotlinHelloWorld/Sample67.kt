fun main() {
    val hashSet = hashSetOf("cat1", "cat2", "cat3", "cat4", "cat5", "cat6", "cat7", "cat8")
    when (hashSet.size) {
        1 -> println("There are few cats.")
        in 2..3 -> println("There are few cats.")
        in 4..6 -> println("There are several cats.")
        7 -> println("There are many cats.")
        else -> println("There are many cats.")
    }
}