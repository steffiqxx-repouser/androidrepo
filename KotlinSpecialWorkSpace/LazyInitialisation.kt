package lazyinitialisation

fun checkHashMapearlyInitialisation() {
    val values = HashMap<Int, String>()

    for (key in 1..5) {
        values[key] = "Early value $key"
    }

    println("Early initialisation: HashMap contains ${values.size} entries.")
}

fun checkHashMapLazyIntialisation() {
    var wasCreated = false
    val values: HashMap<Int, String> by lazy {
        wasCreated = true
        hashMapOf(1 to "Lazy value 1", 2 to "Lazy value 2")
    }

    println("Lazy initialisation before access: wasCreated=$wasCreated")
    println("Lazy initialisation map value: ${values[1]}")
    println("Lazy initialisation after access: wasCreated=$wasCreated")
}
