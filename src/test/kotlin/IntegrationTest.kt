import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class IntegrationTest {
    @Test
    fun `게임이 예상대로 동작한다`() {
        val randomNumbers = listOf(4, 3, 4, 4, 3, 4, 4, 3, 4, 4, 3, 4, 4, 3, 4)
        var numberIndex = 0

        val randomGenerator = RandomNumberGenerator {
            randomNumbers[numberIndex++]
        }

        val cars = Cars(listOf("pobi", "woni", "jun"))
        val attempts = 5

        repeat(attempts) {
            val carRandomNumbers = listOf(
                randomGenerator.generate(),
                randomGenerator.generate(),
                randomGenerator.generate()
            )
            cars.moveAllCars(carRandomNumbers)
        }

        val winners = cars.getWinners()
        assertEquals("pobi, jun", winners)
    }

    @Test
    fun `상태 출력 형식이 정확하다`() {
        val randomNumbers = listOf(4, 3, 4, 4, 3, 4, 4, 3, 4)
        var numberIndex = 0

        val randomGenerator = RandomNumberGenerator {
            randomNumbers[numberIndex++]
        }

        val cars = Cars(listOf("pobi", "woni", "jun"))

        repeat(3) {
            val carRandomNumbers = listOf(
                randomGenerator.generate(),
                randomGenerator.generate(),
                randomGenerator.generate()
            )
            cars.moveAllCars(carRandomNumbers)
        }

        val status = cars.getStatus()
        val lines = status.split("\n")
        assertEquals(3, lines.size)
        assertEquals("pobi : ---", lines[0])
        assertEquals("woni : ", lines[1])
        assertEquals("jun : ---", lines[2])
    }
}
