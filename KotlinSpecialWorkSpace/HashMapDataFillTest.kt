import kotlinx.coroutines.runBlocking

class HashMapDataFillTest {
    fun testPopulateHashMap() = runBlocking {
        val hashMap = HashMapDataFill().populateHashMap()

        check(hashMap.size == 5) { "Expected 5 entries but found ${hashMap.size}" }
        check(hashMap.keys == (1..5).toSet()) { "Unexpected keys: ${hashMap.keys}" }

        for (key in 1..5) {
            check(hashMap[key] == "Value $key") {
                "Expected 'Value $key' for key $key but found '${hashMap[key]}'"
            }
        }
    }
}

fun main() {
    HashMapDataFillTest().testPopulateHashMap()
    println("HashMapDataFillTest passed")
}
