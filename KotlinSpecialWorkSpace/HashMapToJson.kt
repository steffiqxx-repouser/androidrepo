class HashMapToJson {
    fun convertMapValuesToJson(): String {
        val map = hashMapOf(
            1 to "First value",
            2 to "Second value",
            3 to "Third value"
        )

        val values = map.entries.joinToString(separator = ",") { (key, value) ->
            "\"$key\":\"${escapeJson(value)}\""
        }

        return "{\"data\":{$values}}"
    }

    private fun escapeJson(value: String): String =
        buildString {
            value.forEach { character ->
                when (character) {
                    '\\' -> append("\\\\")
                    '"' -> append("\\\"")
                    '\b' -> append("\\b")
                    '\u000C' -> append("\\f")
                    '\n' -> append("\\n")
                    '\r' -> append("\\r")
                    '\t' -> append("\\t")
                    else -> {
                        if (character.code < 0x20) {
                            append("\\u")
                            append(character.code.toString(16).padStart(4, '0'))
                        } else {
                            append(character)
                        }
                    }
                }
            }
        }
}

fun main() {
    val hashMapToJson = HashMapToJson()
    val jsonString = hashMapToJson.convertMapValuesToJson()
    println(jsonString)
}
