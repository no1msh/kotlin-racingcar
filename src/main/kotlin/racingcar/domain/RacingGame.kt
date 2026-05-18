package racingcar.domain

class RacingGame(
    private val cars: Cars,
    private val attemptCount: AttemptCount,
    private val moveStrategy: MoveStrategy,
) {
    fun play(): RacingResult {
        val rounds = mutableListOf<List<Car>>()
        var currentCars = cars

        repeat(attemptCount.value) {
            currentCars = currentCars.move(moveStrategy)
            rounds.add(currentCars.all())
        }

        return RacingResult(
            rounds = rounds.toList(),
            winners = currentCars.winners(),
        )
    }
}
