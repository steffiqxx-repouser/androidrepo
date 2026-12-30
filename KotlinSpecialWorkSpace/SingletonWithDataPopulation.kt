import java.io.File
import java.io.IOException

/**
 * Singleton that writes data to DataPopulation.txt.
 *
 * A Kotlin `object` has exactly one instance, created lazily and
 * thread-safely the first time it is accessed.
 */
object SingletonWithDataPopulation {

    private val file = File("DataPopulation.txt")

    /** Replaces the file contents with the given lines. */
    @Synchronized
    fun populate(lines: List<String>) {
        file.bufferedWriter().use { writer ->
            lines.forEach { writer.appendLine(it) }
        }
    }

    /** Adds one line to the end of the file, creating it if needed. */
    @Synchronized
    fun append(line: String) {
        file.appendText(line + System.lineSeparator())
    }

    /** Returns the file contents, or an empty list if the file doesn't exist. */
    @Synchronized
    fun read(): List<String> =
        if (file.exists()) file.readLines() else emptyList()

    fun filePath(): String = file.absolutePath
}

fun main() {
    try {
        val sampleData = (1..10).map { "Record $it: Sample data entry $it" }

        SingletonWithDataPopulation.populate(sampleData)
        SingletonWithDataPopulation.append("Record 11: Appended entry")

        println("Data written to ${SingletonWithDataPopulation.filePath()}")
        SingletonWithDataPopulation.read().forEach(::println)
    } catch (e: IOException) {
        System.err.println("Could not access DataPopulation.txt: ${e.message}")
    }
}
