class HashMapToJsonTest {
    fun testConvertMapValuesToJson() {
        val json = HashMapToJson().convertMapValuesToJson()

        check(json.startsWith("{\"data\":{"))
        check(json.endsWith("}}"))
        check("\"1\":\"First value\"" in json)
        check("\"2\":\"Second value\"" in json)
        check("\"3\":\"Third value\"" in json)
    }
}

fun main() {
    HashMapToJsonTest().testConvertMapValuesToJson()
    println("HashMapToJsonTest passed")
}
