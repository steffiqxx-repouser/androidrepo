class StudentTest {
    fun equalStudentsAreEqual() {
        val first = Student(1, "Alice")
        val second = Student(1, "Alice")

        check(first == second) { "Students with the same id and name should be equal" }
        check(first.hashCode() == second.hashCode()) {
            "Equal students should have the same hash code"
        }
    }

    fun differentStudentsAreNotEqual() {
        val first = Student(1, "Alice")
        val second = Student(2, "Alice")
        val third = Student(1, "Bob")
        val other: Any = "Alice"

        check(first != second) { "Students with different ids should not be equal" }
        check(first != third) { "Students with different names should not be equal" }
        check(first != other) { "A Student should not equal another type" }
    }
}

fun main() {
    val test = StudentTest()
    test.equalStudentsAreEqual()
    test.differentStudentsAreNotEqual()
    println("StudentTest: passed")
}
