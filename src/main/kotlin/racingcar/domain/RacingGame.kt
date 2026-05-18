package racingcar.domain

class RacingGame(
    initialCars: Cars,
    private val totalRounds: Int,
    private val strategy: MovingStrategy,
) {
    init {
        require(totalRounds > 0) { "시도 횟수는 1 이상이어야 합니다: $totalRounds" }
    }

    var cars: Cars = initialCars
        private set

    fun start(onEachRound: (Cars) -> Unit) {
        repeat(totalRounds) {
            cars = cars.moveAll(strategy)
            onEachRound(cars)
        }
    }

    fun winners(): List<Car> = cars.winners()
}
