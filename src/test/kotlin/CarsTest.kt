import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class CarsTest {
    @Test
    fun `여러 자동차가 모두 전진한다`() {
        val cars = Cars(listOf("pobi", "woni", "jun"))
        cars.moveAllCars(listOf(4, 5, 6))
        assertEquals("pobi : -", cars.getStatus().split("\n")[0])
    }

    @Test
    fun `우승자는 최대 거리에 있는 자동차다`() {
        val cars = Cars(listOf("pobi", "woni", "jun"))
        cars.moveAllCars(listOf(4, 3, 4))
        cars.moveAllCars(listOf(4, 3, 4))
        val winners = cars.getWinners()
        assertEquals("pobi, jun", winners)
    }

    @Test
    fun `여러 자동차가 같은 거리면 모두 우승자다`() {
        val cars = Cars(listOf("pobi", "woni", "jun"))
        cars.moveAllCars(listOf(4, 4, 4))
        val winners = cars.getWinners()
        assertEquals("pobi, woni, jun", winners)
    }
}
