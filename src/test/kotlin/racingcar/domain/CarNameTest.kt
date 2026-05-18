package racingcar.domain

import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test

class CarNameTest {
    @Test
    fun `자동차 이름은 5자까지 가능하다`() {
        val carName = CarName("pobi1")

        assertThat(carName.value).isEqualTo("pobi1")
    }

    @Test
    fun `자동차 이름이 5자를 초과하면 예외가 발생한다`() {
        assertThatThrownBy {
            CarName("pobi12")
        }.isInstanceOf(IllegalArgumentException::class.java)
            .hasMessage("자동차 이름은 5자를 초과할 수 없습니다.")
    }

    @Test
    fun `자동차 이름은 비어 있을 수 없다`() {
        assertThatThrownBy {
            CarName(" ")
        }.isInstanceOf(IllegalArgumentException::class.java)
            .hasMessage("자동차 이름은 비어 있을 수 없습니다.")
    }
}
