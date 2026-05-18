package racingcar.domain

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class CarTest {
    @Test
    fun `이동 조건을 만족하면 한 칸 전진한다`() {
        val car = Car(CarName("pobi"))

        val movedCar = car.moveIf(true)

        assertThat(movedCar.position).isEqualTo(1)
    }

    @Test
    fun `이동 조건을 만족하지 않으면 멈춘다`() {
        val car = Car(CarName("pobi"))

        val stoppedCar = car.moveIf(false)

        assertThat(stoppedCar.position).isZero()
    }
}
