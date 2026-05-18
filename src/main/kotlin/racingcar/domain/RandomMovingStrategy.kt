package racingcar.domain

import kotlin.random.Random

class RandomMovingStrategy(
    private val random: Random = Random.Default,
) : MovingStrategy {
    override fun shouldMove(): Boolean = random.nextInt(RANDOM_BOUND) >= MOVE_THRESHOLD

    companion object {
        private const val RANDOM_BOUND = 10
        private const val MOVE_THRESHOLD = 4
    }
}
