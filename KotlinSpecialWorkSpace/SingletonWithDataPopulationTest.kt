import java.io.File

class SingletonWithDataPopulationTest {
    private val dataFile: File
        get() = File(SingletonWithDataPopulation.filePath())

    fun testPopulateReplacesFileContents() {
        SingletonWithDataPopulation.populate(listOf("First", "Second", "Third"))

        check(dataFile.readLines() == listOf("First", "Second", "Third")) {
            "populate() should replace the file contents"
        }
    }

    fun testAppendAddsLineToEnd() {
        SingletonWithDataPopulation.populate(listOf("Existing"))
        SingletonWithDataPopulation.append("Appended")

        check(dataFile.readLines() == listOf("Existing", "Appended")) {
            "append() should add a line after the existing contents"
        }
    }

    fun testReadReturnsEmptyListWhenFileDoesNotExist() {
        dataFile.delete()

        check(SingletonWithDataPopulation.read().isEmpty()) {
            "read() should return an empty list when the file does not exist"
        }
    }

    fun testFilePathAndSingletonIdentity() {
        check(dataFile.absolutePath == SingletonWithDataPopulation.filePath()) {
            "filePath() should return the data file's absolute path"
        }
        check(SingletonWithDataPopulation === SingletonWithDataPopulation) {
            "SingletonWithDataPopulation should expose one object instance"
        }
    }
}

fun main() {
    val dataFile = File(SingletonWithDataPopulation.filePath())
    val originalContents = if (dataFile.exists()) dataFile.readText() else null

    try {
        val test = SingletonWithDataPopulationTest()
        test.testPopulateReplacesFileContents()
        test.testAppendAddsLineToEnd()
        test.testReadReturnsEmptyListWhenFileDoesNotExist()
        test.testFilePathAndSingletonIdentity()
        println("SingletonWithDataPopulationTest passed")
    } finally {
        if (originalContents == null) {
            dataFile.delete()
        } else {
            dataFile.writeText(originalContents)
        }
    }
}
