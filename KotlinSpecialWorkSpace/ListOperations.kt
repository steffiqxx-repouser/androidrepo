class ListOperations(initialValues: List<String> = listOf("Apple", "Banana", "Cherry")) {
    private val values: MutableList<String> = initialValues.toMutableList()

    fun add(value: String) {
        values.add(value)
    }

    fun addAt(index: Int, value: String) {
        values.add(index, value)
    }

    fun remove(value: String): Boolean = values.remove(value)

    fun removeAt(index: Int): String = values.removeAt(index)

    fun update(index: Int, value: String): String = values.set(index, value)

    fun get(index: Int): String = values[index]

    fun contains(value: String): Boolean = values.contains(value)

    fun indexOf(value: String): Int = values.indexOf(value)

    fun size(): Int = values.size

    fun isEmpty(): Boolean = values.isEmpty()

    fun sort() {
        values.sort()
    }

    fun reverse() {
        values.reverse()
    }

    fun clear() {
        values.clear()
    }

    fun getAll(): List<String> = values.toList()

    fun forEach(operation: (String) -> Unit) {
        values.forEach(operation)
    }
}

fun main() {
    val listOperations = ListOperations()
    listOperations.add("Date")
    listOperations.update(1, "Blueberry")
    listOperations.forEach { println(it) }
}
