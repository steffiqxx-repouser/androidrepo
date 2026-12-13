class SpecificStringSearch {
    fun errorStringSearch(searchText: String): List<String> {
        val customMultilineString = """
            The error occurred due to MySQL database connection timed out.
            The investigating team started the investigation at 3:53 pm.
            The investigation stopped at 4:08 pm.
            The error found was not due to MySQL database connection timed out.
            The error came because the services failed simultaneously.
        """.trimIndent()

        return customMultilineString
            .lineSequence()
            .filter { line -> line.contains(searchText, ignoreCase = true) }
            .toList()
    }

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val matchingLines = SpecificStringSearch().errorStringSearch("error")
            matchingLines.forEach(::println)
        }
    }
}
