import java.util.HashMap
import java.util.HashSet

class PerformanceDifferenceBetweenHashMapAndHashSet(
    private val entryCount: Int = 100_000
) {
    init {
        require(entryCount > 0) { "entryCount must be greater than zero" }
    }

    fun run() {
        val keys = IntArray(entryCount) { it }
        val initialCapacity = (entryCount / 0.75f).toInt() + 1
        val populatedMap = HashMap<Int, Int>(initialCapacity)
        val populatedSet = HashSet<Int>(initialCapacity)
        keys.forEach { key ->
            populatedMap[key] = key
            populatedSet.add(key)
        }

        println("Median time per operation over $MEASUREMENT_COUNT runs ($entryCount entries):")
        println("Operation                 HashMap          HashSet")
        println("Insert (ns/entry)          ${measure { insertIntoMap(keys, initialCapacity) }}       ${measure { insertIntoSet(keys, initialCapacity) }}")
        println("Contains (ns/entry)        ${measure { checkMapContains(populatedMap, keys) }}       ${measure { checkSetContains(populatedSet, keys) }}")
        println("Iteration (ns/entry)       ${measure { iterateMap(populatedMap) }}       ${measure { iterateSet(populatedSet) }}")
        println("Timings are illustrative; JVM, hardware, and workload can change the results.")
    }

    private fun insertIntoMap(keys: IntArray, initialCapacity: Int) {
        val map = HashMap<Int, Int>(initialCapacity)
        keys.forEach { key -> map[key] = key }
        check(map.size == entryCount)
    }

    private fun insertIntoSet(keys: IntArray, initialCapacity: Int) {
        val set = HashSet<Int>(initialCapacity)
        keys.forEach { key -> set.add(key) }
        check(set.size == entryCount)
    }

    private fun checkMapContains(map: Map<Int, Int>, keys: IntArray) {
        var found = 0
        keys.forEach { if (map.containsKey(it)) found++ }
        check(found == entryCount)
    }

    private fun checkSetContains(set: Set<Int>, keys: IntArray) {
        var found = 0
        keys.forEach { if (set.contains(it)) found++ }
        check(found == entryCount)
    }

    private fun iterateMap(map: Map<Int, Int>) {
        var sum = 0L
        map.forEach { (key, _) -> sum += key }
        check(sum == expectedSum())
    }

    private fun iterateSet(set: Set<Int>) {
        var sum = 0L
        set.forEach { sum += it }
        check(sum == expectedSum())
    }

    private fun expectedSum(): Long = (entryCount.toLong() - 1) * entryCount / 2

    private fun measure(operation: () -> Unit): Long {
        repeat(WARMUP_COUNT) { operation() }
        val samples = LongArray(MEASUREMENT_COUNT) {
            val start = System.nanoTime()
            operation()
            System.nanoTime() - start
        }
        samples.sort()
        return samples[MEASUREMENT_COUNT / 2] / entryCount
    }

    companion object {
        private const val WARMUP_COUNT = 3
        private const val MEASUREMENT_COUNT = 7

        @JvmStatic
        fun main(args: Array<String>) {
            PerformanceDifferenceBetweenHashMapAndHashSet().run()
        }
    }
}
