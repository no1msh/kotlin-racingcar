package racingcar.domain

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource

class CarTest {

    @ParameterizedTest
    @ValueSource(strings = ["pobi", "abcde", "a"])
    fun `자동차 생성_이름이_5자_이하`(name: String) {
        val car = Car(name)
        assertThat(car.name).isEqualTo(name)
        assertThat(car.position).isZero()
    }

    @ParameterizedTest
    @ValueSource(strings = ["abcdef", "123456", "abcdefg"])
    fun `자동차 생성_이름이_5자_초과시_예외`(name: String) {
        assertThrows<IllegalArgumentException> { Car(name) }
    }

    @ParameterizedTest
    @ValueSource(booleans = [true, false])
    fun `전진_조건에_따라_움직인다`(condition: Boolean) {
        val car = Car("pobi")
        car.move(condition)
        assertThat(car.position).isEqualTo(if (condition) 1 else 0)
    }

    @Test
    fun `position은_외부에서_변경할_수_없다`() {
        val car = Car("pobi", 10)
        assertThat(car.position).isEqualTo(10)
    }
}
