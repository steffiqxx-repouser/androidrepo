class HashMapPerformanceIssueInspectionTest {
    fun testInspectHashMapPerformanceIssue() {
        val updatedValues = inspectHashMapPerformanceIssue()

        check(updatedValues.size == 755)
        check(updatedValues.keys == (1..755).toSet())
        check(updatedValues.all { (key, value) -> value == "Value $key" + "abc" })
    }
}

fun main() {
    HashMapPerformanceIssueInspectionTest().testInspectHashMapPerformanceIssue()
    println("HashMapPerformanceIssueInspectionTest passed")
}
