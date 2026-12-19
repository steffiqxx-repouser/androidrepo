import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

class HashMapDataFill {
    suspend fun populateHashMap(): HashMap<Int, String> {
        val hashMap = HashMap<Int, String>()

        coroutineScope {
            launch {
                for (key in 1..5) {
                    hashMap[key] = "Value $key"
                    delay(10)
                }
            }
        }

        return hashMap
    }
}

fun main() = runBlocking {
    val hashMapDataFill = HashMapDataFill()
    val hashMap = hashMapDataFill.populateHashMap()

    hashMap.forEach { (key, value) ->
        println("$key = $value")
    }
}
