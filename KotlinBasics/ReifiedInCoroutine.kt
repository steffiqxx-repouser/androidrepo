import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

inline suspend fun <reified T> printTypeAndValue(value: T) {
    delay(100)
    println("${T::class.simpleName}: $value")
}

fun main() {
    runBlocking {
        launch {
            printTypeAndValue(42)
            printTypeAndValue("Kotlin")
            printTypeAndValue(listOf("coroutines", "reified types"))
        }
    }
}
