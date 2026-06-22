import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals

class CarTest {
    @Test
    fun `자동차는 이름이 5자 이하여야 한다`() {
        val car = Car("pobi")
        assertEquals("pobi", car.name)
    }

    @Test
    fun `자동차는 이름이 5자를 초과하면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            Car("abcdef")
        }
    }

    @Test
    fun `자동차는 무작위 값이 4 이상이면 전진한다`() {
        val car = Car("pobi")
        car.moveIfPossible(4)
        assertEquals(1, car.position)
    }

    @Test
    fun `자동차는 무작위 값이 3 이하면 멈춘다`() {
        val car = Car("pobi")
        car.moveIfPossible(3)
        assertEquals(0, car.position)
    }

    @Test
    fun `자동차는 상태를 문자열로 반환한다`() {
        val car = Car("pobi")
        car.moveIfPossible(4)
        car.moveIfPossible(4)
        car.moveIfPossible(3)
        assertEquals("pobi : --", car.getStatus())
    }
}
