package racingcar.domain

import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test

class CarsTest {
    @Test
    fun `우승자는 가장 멀리 이동한 자동차다`() {
        val cars =
            Cars(
                listOf(
                    Car("pobi", 3),
                    Car("woni", 1),
                    Car("jun", 3),
                ),
            )

        val winners = cars.winners()

        assertThat(winners.map { it.name.value }).containsExactly("pobi", "jun")
    }

    @Test
    fun `모든 자동차를 전진시킨다`() {
        val cars = Cars(listOf(Car("a"), Car("b")))

        val moved = cars.moveAll { true }

        assertThat(moved.values.map { it.position }).containsExactly(1, 1)
    }

    @Test
    fun `moveAll 은 원본을 변경하지 않는다`() {
        val cars = Cars(listOf(Car("a"), Car("b")))

        cars.moveAll { true }

        assertThat(cars.values.map { it.position }).containsExactly(0, 0)
    }

    @Test
    fun `빈 목록으로 생성할 수 없다`() {
        assertThatThrownBy { Cars(emptyList()) }
            .isInstanceOf(IllegalArgumentException::class.java)
    }

    @Test
    fun `중복된 이름은 허용되지 않는다`() {
        assertThatThrownBy { Cars.of(listOf("pobi", "pobi")) }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining("중복")
    }
}
