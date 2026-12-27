import java.io.File

fun main() {
    val workingDirectory = File(System.getProperty("user.dir"))
    val workspaceDirectory =
        if (workingDirectory.name == "KotlinSpecialWorkSpace") workingDirectory
        else workingDirectory.resolve("KotlinSpecialWorkSpace")

    val abcLines = workspaceDirectory.resolve("abc.txt").readLines()
    val defLines = workspaceDirectory.resolve("def.txt").readLines()

    require(abcLines.size == 24) { "abc.txt must contain 24 lines" }
    require(defLines.size == 24) { "def.txt must contain 24 lines" }

    val similarCharacters = buildString {
        abcLines.zip(defLines).forEach { (abcLine, defLine) ->
            abcLine.forEach { character ->
                if (character in defLine) append(character)
            }
        }
    }

    println(similarCharacters)
}
