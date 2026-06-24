package racingcar.domain

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class RacingGameTest {

    @Test
    fun `레이싱_게임_실행_모든_라운드_결과_반환`() {
        val game = RacingGame("pobi,woni,jun", 3)
        val result = game.race { true }
        assertThat(result.rounds).hasSize(4)
        assertThat(result.rounds[0].carSnapshots.all { it.position == 0 }).isTrue
        assertThat(result.rounds[3].carSnapshots.all { it.position == 3 }).isTrue
    }

    @Test
    fun `우승자_이름_반환`() {
        val game = RacingGame("pobi,woni", 1)
        val result = game.race { true }
        assertThat(result.winnerNames).containsExactly("pobi", "woni")
    }

    @Test
    fun `시도_횟수_0이하_예외`() {
        assertThrows<IllegalArgumentException> { RacingGame("pobi", 0) }
    }
}
