class Cars(names: List<String>) {
    private val cars: List<Car> = names.map { Car(it) }

    fun moveAllCars(randomNumbers: List<Int>) {
        cars.forEachIndexed { index, car ->
            car.moveIfPossible(randomNumbers[index])
        }
    }

    fun getStatus(): String {
        return cars.joinToString("\n") { it.getStatus() }
    }

    fun printStatus() {
        println(getStatus())
    }

    fun getWinners(): String {
        val maxPosition = cars.maxOf { it.position }
        return cars
            .filter { it.position == maxPosition }
            .map { it.name }
            .joinToString(", ")
    }
}
