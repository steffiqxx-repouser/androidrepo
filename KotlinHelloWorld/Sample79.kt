fun main() {
    feedAnimal("Dog")

    val animals = listOf("Cat", "Rabbit", "Cow")
    feedAnimals(animals)
}

fun feedAnimal(animal: String) {
    println("Here is a message to feed $animal.")
}

fun feedAnimals(animals: List<String>) {
    for (animal in animals) {
        feedAnimal(animal)
    }
}
