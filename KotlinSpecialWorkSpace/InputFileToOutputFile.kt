import java.io.File

class InputFileToOutputFile(
    private val inputFile: File = File("inputFile.txt"),
    private val outputFile: File = File("outputFile.txt")
) {
    fun copyText() {
        outputFile.writeText(inputFile.readText(Charsets.UTF_8), Charsets.UTF_8)
    }
}

fun main() {
    InputFileToOutputFile().copyText()
}
