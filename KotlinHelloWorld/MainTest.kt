class MainTest {
    fun testAdd() {
        assertEquals(80, add(42, 38))
    }

    fun testGreet() {
        assertEquals("Hello steffi", greet("steffi"))
    }

    fun testPrintDetailsStudent() {
        assertEquals("student passed with 83.37%", printDetails(17))
    }

    fun testPrintDetailsAdult() {
        val result = printDetails(24)
        assertEquals(
            "adult faced hidden demonic not outright demonic " +
                "children based students passed with 99.95%  and and got education and" +
                " home loan at 7.5% and got married at 27 years of age",
            result
        )
    }
}

fun main() {
    val tests = MainTest()
    tests.testAdd()
    tests.testGreet()
    tests.testPrintDetailsStudent()
    tests.testPrintDetailsAdult()
    println("MainTest: 4 tests passed")
}
