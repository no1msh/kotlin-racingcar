package racingcar.domain

data class RacingResult(
    val rounds: List<List<Car>>,
    val winners: List<Car>,
) {
    fun winnerNames(): List<String> = winners.map { winner -> winner.name.value }
}
