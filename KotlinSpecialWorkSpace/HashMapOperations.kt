class HashMapOperations(initialValues: Map<Int, String> = mapOf(
    1 to "Apple",
    2 to "Banana",
    3 to "Cherry"
)) {
    private val values: MutableMap<Int, String> = initialValues.toMutableMap()

    fun put(key: Int, value: String): String? = values.put(key, value)

    fun putAll(entries: Map<Int, String>) {
        values.putAll(entries)
    }

    fun get(key: Int): String? = values[key]

    fun remove(key: Int): String? = values.remove(key)

    fun update(key: Int, value: String): String? {
        if (!values.containsKey(key)) {
            return null
        }
        return values.put(key, value)
    }

    fun containsKey(key: Int): Boolean = values.containsKey(key)

    fun containsValue(value: String): Boolean = values.containsValue(value)

    fun size(): Int = values.size

    fun isEmpty(): Boolean = values.isEmpty()

    fun keys(): Set<Int> = values.keys.toSet()

    fun values(): Collection<String> = values.values.toList()

    fun entries(): Set<Map.Entry<Int, String>> = values.entries.toSet()

    fun clear() {
        values.clear()
    }

    fun getAll(): Map<Int, String> = values.toMap()

    fun forEach(operation: (Int, String) -> Unit) {
        values.forEach(operation)
    }
}

fun main() {
    val hashMapOperations = HashMapOperations()
    hashMapOperations.put(4, "Date")
    hashMapOperations.update(2, "Blueberry")
    hashMapOperations.forEach { key, value -> println("$key = $value") }
}
