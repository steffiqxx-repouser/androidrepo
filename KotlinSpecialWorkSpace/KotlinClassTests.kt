private fun testSpecificStringSearch() {
    val search = SpecificStringSearch()
    val matchingLines = search.errorStringSearch("error")

    check(matchingLines.size == 3)
    check(matchingLines.all { it.contains("error", ignoreCase = true) })
    check(search.errorStringSearch("MYSQL").size == 2)
    check(search.errorStringSearch("not present").isEmpty())
    check(search.errorStringSearch("").size == 5)
}

private fun testHashMapToJson() {
    val json = HashMapToJson().convertMapValuesToJson()

    check(json.startsWith("{\"data\":{"))
    check(json.endsWith("}}"))
    check("\"1\":\"First value\"" in json)
    check("\"2\":\"Second value\"" in json)
    check("\"3\":\"Third value\"" in json)
}

private fun testHashMapPerformanceIssueInspection() {
    val updatedValues = inspectHashMapPerformanceIssue()

    check(updatedValues.size == 755)
    check(updatedValues.keys == (1..755).toSet())
    check(updatedValues.all { (key, value) -> value == "Value $key" + "abc" })
}

fun main() {
    testSpecificStringSearch()
    testHashMapToJson()
    testHashMapPerformanceIssueInspection()
    println("All tests passed")
}
