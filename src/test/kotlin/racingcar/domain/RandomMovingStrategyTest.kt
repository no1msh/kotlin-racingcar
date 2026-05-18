package racingcar.domain

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import kotlin.random.Random

class RandomMovingStrategyTest {
    @Test
    fun `난수가 4 이상이면 전진한다`() {
        val strategy = RandomMovingStrategy(fixedRandom(4))
        assertThat(strategy.shouldMove()).isTrue()
    }

    @Test
    fun `난수가 3 이하면 멈춘다`() {
        val strategy = RandomMovingStrategy(fixedRandom(3))
        assertThat(strategy.shouldMove()).isFalse()
    }

    @Test
    fun `난수가 9면 전진한다`() {
        val strategy = RandomMovingStrategy(fixedRandom(9))
        assertThat(strategy.shouldMove()).isTrue()
    }

    @Test
    fun `난수가 0이면 멈춘다`() {
        val strategy = RandomMovingStrategy(fixedRandom(0))
        assertThat(strategy.shouldMove()).isFalse()
    }

    private fun fixedRandom(value: Int): Random =
        object : Random() {
            override fun nextBits(bitCount: Int): Int = value

            override fun nextInt(until: Int): Int = value
        }
}
