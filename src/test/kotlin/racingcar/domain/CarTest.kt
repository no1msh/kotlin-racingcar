package racingcar.domain

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class CarTest {
    @Test
    fun `전진 조건이면 위치가 1 증가한다`() {
        val moved = Car("pobi").move(MovingStrategy { true })
        assertThat(moved.position).isEqualTo(1)
    }

    @Test
    fun `전진 조건이 아니면 위치가 그대로다`() {
        val stayed = Car("pobi").move(MovingStrategy { false })
        assertThat(stayed.position).isEqualTo(0)
    }

    @Test
    fun `이동은 불변 객체로 새로운 Car를 반환한다`() {
        val origin = Car("pobi")
        val moved = origin.move(MovingStrategy { true })
        assertThat(origin.position).isEqualTo(0)
        assertThat(moved.position).isEqualTo(1)
        assertThat(moved.name).isEqualTo(origin.name)
    }
}
