class Student(private val id: Int, private val name: String) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Student) return false

        return id == other.id && name == other.name
    }

    override fun hashCode(): Int {
        var result = id
        result = 31 * result + name.hashCode()
        return result
    }

    override fun toString(): String = "Student(id=$id, name=$name)"
}

fun main() {
    val students = listOf(
        Student(1, "Alice"),
        Student(1, "Alice"),
        Student(2, "Bob")
    )

    val firstEqualsSecond = students[0].equals(students[1])
    println("First student: ${students[0]}")
    println("Second student: ${students[1]}")
    println("Are the first and second students equal? $firstEqualsSecond")
}
