package racingcar.domain

data class CarSnapshot(val name: String, val position: Int)

data class RoundSnapshot(val carSnapshots: List<CarSnapshot>)

data class GameResult(
    val rounds: List<RoundSnapshot>,
    val winnerNames: List<String>
)
