package racingcar.domain

import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test

class CarsTest {
    @Test
    fun `자동차 이름 목록으로 자동차들을 생성한다`() {
        val cars = Cars.from(listOf("pobi", " woni ", "jun"))

        assertThat(cars.all().map { car -> car.name.value })
            .containsExactly("pobi", "woni", "jun")
    }

    @Test
    fun `자동차 이름은 한 개 이상 필요하다`() {
        assertThatThrownBy {
            Cars.from(emptyList())
        }.isInstanceOf(IllegalArgumentException::class.java)
            .hasMessage("자동차 이름은 한 개 이상 입력해야 합니다.")
    }

    @Test
    fun `가장 멀리 이동한 자동차들이 우승자다`() {
        val cars =
            Cars.from(listOf("pobi", "woni", "jun"))
                .move(SequenceMoveStrategy(listOf(true, false, true)))
                .move(SequenceMoveStrategy(listOf(true, true, true)))

        assertThat(cars.winners().map { car -> car.name.value })
            .containsExactly("pobi", "jun")
    }
}
