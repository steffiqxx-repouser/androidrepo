class SpecificStringSearchTest {
    fun testErrorStringSearch() {
        val search = SpecificStringSearch()
        val matchingLines = search.errorStringSearch("error")

        check(matchingLines.size == 3)
        check(matchingLines.all { it.contains("error", ignoreCase = true) })
        check(search.errorStringSearch("MYSQL").size == 2)
        check(search.errorStringSearch("not present").isEmpty())
        check(search.errorStringSearch("").size == 5)
    }
}

fun main() {
    SpecificStringSearchTest().testErrorStringSearch()
    println("SpecificStringSearchTest passed")
}
