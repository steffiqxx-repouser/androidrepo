fun main() {
    print("Enter a year: ")
    val year = readlnOrNull()?.toIntOrNull()

    if (year == null) {
        println("Please enter a valid year.")
        return
    }

    val isLeapYear = year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)

    val months = listOf(
        "January" to 31,
        "February" to if (isLeapYear) 29 else 28,
        "March" to 31,
        "April" to 30,
        "May" to 31,
        "June" to 30,
        "July" to 31,
        "August" to 31,
        "September" to 30,
        "October" to 31,
        "November" to 30,
        "December" to 31
    )

    for ((month, days) in months) {
        println("$month has $days days")
    }
}