import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    launch {
        for (number in 1..100) {
            if (number == 50) {
                delay(1000)
            }

            println("$number * 3.5 = ${number * 3.5}")
        }
    }
}
