package racingcar.view

import racingcar.domain.Car
import racingcar.domain.Cars

object OutputView {
    private const val POSITION_MARK = "-"
    private const val WINNER_DELIMITER = ", "

    fun printResultHeader() {
        println()
        println("실행 결과")
    }

    fun printCars(cars: Cars) {
        cars.values.forEach { car -> println(format(car)) }
        println()
    }

    fun printWinners(winners: List<Car>) {
        val names = winners.joinToString(WINNER_DELIMITER) { it.name.value }
        println("최종 우승자: $names")
    }

    private fun format(car: Car): String = "${car.name.value} : ${POSITION_MARK.repeat(car.position)}"
}
