package racingcar.domain

import kotlin.random.Random

class RandomNumberGenerator : NumberGenerator {
    override fun generate(): Int = Random.nextInt(RANDOM_MIN, RANDOM_MAX_EXCLUSIVE)

    companion object {
        private const val RANDOM_MIN = 0
        private const val RANDOM_MAX_EXCLUSIVE = 10
    }
}
