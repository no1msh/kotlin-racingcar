package racingcar.domain

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class RandomMoveStrategyTest {
    @Test
    fun `무작위 값이 4 이상이면 전진한다`() {
        val moveStrategy = RandomMoveStrategy { 4 }

        assertThat(moveStrategy.canMove()).isTrue()
    }

    @Test
    fun `무작위 값이 4 미만이면 멈춘다`() {
        val moveStrategy = RandomMoveStrategy { 3 }

        assertThat(moveStrategy.canMove()).isFalse()
    }
}
