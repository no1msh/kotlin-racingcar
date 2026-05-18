package racingcar.domain

import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test

class CarNameTest {
    @Test
    fun `5자 이하 이름은 정상 생성된다`() {
        val name = CarName("pobi")
        assertThat(name.value).isEqualTo("pobi")
    }

    @Test
    fun `정확히 5자 이름도 허용된다`() {
        val name = CarName("abcde")
        assertThat(name.value).isEqualTo("abcde")
    }

    @Test
    fun `5자를 초과하는 이름은 예외가 발생한다`() {
        assertThatThrownBy { CarName("abcdef") }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining("5자를 초과할 수 없습니다")
    }

    @Test
    fun `공백 이름은 예외가 발생한다`() {
        assertThatThrownBy { CarName("   ") }
            .isInstanceOf(IllegalArgumentException::class.java)
    }
}
