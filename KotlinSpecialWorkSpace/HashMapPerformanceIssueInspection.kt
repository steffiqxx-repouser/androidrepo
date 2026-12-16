fun inspectHashMapPerformanceIssue(): Map<Int, String> {
    val hashMap = HashMap<Int, String>()

    for (key in 1..755) {
        hashMap[key] = "Value $key"
    }

    val startTime = System.nanoTime()
    for ((key, value) in hashMap) {
        hashMap[key] = value + "abc"
    }
    val elapsedTimeNanos = System.nanoTime() - startTime

    println("Updated ${hashMap.size} entries in $elapsedTimeNanos ns")
    return hashMap
}

fun main() {
    inspectHashMapPerformanceIssue()
}
