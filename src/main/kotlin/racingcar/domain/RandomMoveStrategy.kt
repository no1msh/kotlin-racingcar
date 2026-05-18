package racingcar.domain

class RandomMoveStrategy(
    private val numberGenerator: NumberGenerator = RandomNumberGenerator(),
) : MoveStrategy {
    override fun canMove(): Boolean = numberGenerator.generate() >= MOVE_THRESHOLD

    companion object {
        private const val MOVE_THRESHOLD = 4
    }
}
