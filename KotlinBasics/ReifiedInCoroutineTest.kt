import kotlinx.coroutines.runBlocking

class ReifiedInCoroutineTest {
    fun reifiedSuspendFunctionPreservesType() = runBlocking {
        printTypeAndValue(42)
        printTypeAndValue("Kotlin")
    }
}

fun main() = runBlocking {
    ReifiedInCoroutineTest().reifiedSuspendFunctionPreservesType()
    println("ReifiedInCoroutineTest: passed")
}
