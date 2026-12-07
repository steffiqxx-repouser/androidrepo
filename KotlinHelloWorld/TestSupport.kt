fun assertEquals(expected: Any?, actual: Any?) {
    if (expected != actual) {
        throw AssertionError("Expected <$expected>, but was <$actual>")
    }
}

fun assertTrue(actual: Boolean) {
    if (!actual) {
        throw AssertionError("Expected true, but was false")
    }
}

fun assertFalse(actual: Boolean) {
    if (actual) {
        throw AssertionError("Expected false, but was true")
    }
}

inline fun <reified T : Throwable> assertFailsWith(block: () -> Unit): T {
    try {
        block()
    } catch (error: Throwable) {
        if (error is T) {
            return error
        }
        throw AssertionError("Expected ${T::class.simpleName}, but was ${error::class.simpleName}", error)
    }
    throw AssertionError("Expected an exception")
}
