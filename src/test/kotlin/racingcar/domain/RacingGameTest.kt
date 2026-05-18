package racingcar.domain

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class RacingGameTest {
    @Test
    fun `시도 횟수만큼 경주하고 매 라운드 결과와 최종 우승자를 반환한다`() {
        val racingGame =
            RacingGame(
                cars = Cars.from(listOf("pobi", "woni", "jun")),
                attemptCount = AttemptCount(2),
                moveStrategy =
                    SequenceMoveStrategy(
                        listOf(
                            true,
                            false,
                            true,
                            false,
                            true,
                            true,
                        ),
                    ),
            )

        val result = racingGame.play()

        assertThat(result.rounds.map { cars -> cars.map { car -> car.position } })
            .containsExactly(
                listOf(1, 0, 1),
                listOf(1, 1, 2),
            )
        assertThat(result.winnerNames()).containsExactly("jun")
    }
}
