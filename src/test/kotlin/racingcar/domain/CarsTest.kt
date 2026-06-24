package racingcar.domain

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class CarsTest {

    @Test
    fun `자동차_목록_생성`() {
        val cars = Cars(listOf("pobi", "woni", "jun"))
        assertThat(cars.cars).hasSize(3)
    }

    @Test
    fun `모든_자동차가_전진_조건에_따라_움직인다`() {
        val cars = Cars(listOf("pobi", "woni"))
        var callCount = 0
        cars.moveAll { callCount++; true }
        assertThat(callCount).isEqualTo(2)
        assertThat(cars.cars.all { it.position == 1 }).isTrue
    }

    @Test
    fun `모든_자동차가_정지한다`() {
        val cars = Cars(listOf("pobi", "woni"))
        cars.moveAll { false }
        assertThat(cars.cars.all { it.position == 0 }).isTrue
    }

    @Test
    fun `우승자_찾기_단독`() {
        val cars = Cars(listOf("pobi", "woni"))
        cars.cars[0].move(true)
        val winners = cars.findWinners()
        assertThat(winners).hasSize(1)
        assertThat(winners[0].name).isEqualTo("pobi")
    }

    @Test
    fun `우승자_찾기_공동`() {
        val cars = Cars(listOf("pobi", "woni"))
        cars.cars[0].move(true)
        cars.cars[1].move(true)
        val winners = cars.findWinners()
        assertThat(winners).hasSize(2)
    }

    @Test
    fun `빈_이름_목록으로_생성시_예외`() {
        assertThrows<IllegalArgumentException> { Cars(emptyList()) }
    }

    @Test
    fun `중복된_이름으로_생성시_예외`() {
        assertThrows<IllegalArgumentException> { Cars(listOf("pobi", "pobi")) }
    }
}
