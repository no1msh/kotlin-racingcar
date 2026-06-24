package racingcar.domain

class RacingGame(carNamesInput: String, private val attempts: Int) {

    private val cars: Cars

    init {
        require(attempts > 0) { "시도 횟수는 1 이상이어야 합니다." }
        cars = parseCarNames(carNamesInput).let { Cars(it) }
    }

    fun race(movingStrategy: () -> Boolean): GameResult {
        val rounds = mutableListOf<RoundSnapshot>()
        rounds.add(snapshotCurrentRound())
        repeat(attempts) {
            cars.moveAll(movingStrategy)
            rounds.add(snapshotCurrentRound())
        }
        val winners = cars.findWinners()
        return GameResult(rounds, winners.map { it.name })
    }

    private fun snapshotCurrentRound(): RoundSnapshot {
        return RoundSnapshot(cars.cars.map { CarSnapshot(it.name, it.position) })
    }

    private fun parseCarNames(input: String): List<String> {
        return input.split(",").map { it.trim() }.filter { it.isNotEmpty() }
    }
}
