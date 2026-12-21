class SampleListFunctionsTest {
    fun testPopulateArrayListAndWriteNumbers() {
        val numbers = populateArrayList()
        val numberSet = writeNumbers(numbers)

        check(numbers == listOf(10, 20, 30, 20, 40, 10))
        check(numberSet == setOf(10, 20, 30, 40))
    }
}

fun main() {
    SampleListFunctionsTest().testPopulateArrayListAndWriteNumbers()
    println("SampleListFunctionsTest passed")
}
