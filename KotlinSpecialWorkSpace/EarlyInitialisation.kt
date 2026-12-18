package earlyinitialisation

fun checkHashMapearlyInitialisation() {
    val values = HashMap<Int, String>()

    for (key in 1..5) {
        values[key] = "Early value $key"
    }

    println("Early initialisation: HashMap contains ${values.size} entries.")
}

fun checkHashMapLazyIntialisation() {
    var isInitialised = false
    val values: HashMap<Int, String> by lazy {
        isInitialised = true
        hashMapOf(1 to "Lazy value 1", 2 to "Lazy value 2")
    }

    println("Lazy initialisation before access: isInitialised=$isInitialised")
    println("Lazy initialisation map value: ${values[1]}")
    println("Lazy initialisation after access: isInitialised=$isInitialised")
}
