class HashMapToListConvertor {
    fun createHashMap(): HashMap<Int, List<String>> {
        return hashMapOf(
            1 to listOf("Apple", "Mango"),
            2 to listOf("Car", "Bike"),
            3 to listOf("Kotlin", "Java")
        )
    }

    fun convertToList(hashMap: HashMap<Int, List<String>>): List<Pair<Int, List<String>>> {
        return hashMap.map { (key, values) -> key to values }
    }
}

fun main() {
    val convertor = HashMapToListConvertor()
    val hashMap = convertor.createHashMap()
    val convertedList = convertor.convertToList(hashMap)

    println("List elements:")
    convertedList.forEach { (key, values) ->
        println("Key: $key, Values: $values")
    }
}
