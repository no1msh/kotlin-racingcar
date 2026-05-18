package racingcar.domain

import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test

class RacingGameTest {
    @Test
    fun `지정한 횟수만큼 라운드를 실행한다`() {
        val game =
            RacingGame(
                initialCars = Cars.of(listOf("pobi", "woni")),
                totalRounds = 3,
                strategy = MovingStrategy { true },
            )

        var roundCount = 0
        game.start { roundCount++ }

        assertThat(roundCount).isEqualTo(3)
        assertThat(game.cars.values.map { it.position }).containsOnly(3)
    }

    @Test
    fun `항상 전진하는 전략이면 모두가 우승한다`() {
        val game =
            RacingGame(
                initialCars = Cars.of(listOf("pobi", "woni", "jun")),
                totalRounds = 5,
                strategy = MovingStrategy { true },
            )

        game.start { }

        assertThat(game.winners().map { it.name.value })
            .containsExactly("pobi", "woni", "jun")
    }

    @Test
    fun `시도 횟수는 1 이상이어야 한다`() {
        assertThatThrownBy {
            RacingGame(
                initialCars = Cars.of(listOf("pobi")),
                totalRounds = 0,
                strategy = MovingStrategy { true },
            )
        }.isInstanceOf(IllegalArgumentException::class.java)
    }

    @Test
    fun `라운드 콜백은 매 라운드마다 현재 상태를 전달한다`() {
        val game =
            RacingGame(
                initialCars = Cars.of(listOf("pobi")),
                totalRounds = 3,
                strategy = MovingStrategy { true },
            )

        val positions = mutableListOf<Int>()
        game.start { cars -> positions += cars.values.first().position }

        assertThat(positions).containsExactly(1, 2, 3)
    }
}
