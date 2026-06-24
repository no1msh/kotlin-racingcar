package racingcar.domain

class Cars(carNames: List<String>) {
    val cars: List<Car> = carNames.map { Car(it) }

    init {
        require(carNames.toSet().size == carNames.size) { "자동차 이름은 중복될 수 없습니다." }
        require(cars.isNotEmpty()) { "자동차는 최소 1대 이상이어야 합니다." }
    }

    fun moveAll(strategy: () -> Boolean) {
        cars.forEach { it.move(strategy()) }
    }

    fun findWinners(): List<Car> {
        val maxPosition = cars.maxOf { it.position }
        return cars.filter { it.position == maxPosition }
    }
}
