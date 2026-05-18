package racingcar.view

import racingcar.domain.Car
import racingcar.domain.RacingResult

object OutputView {
    fun printResult(result: RacingResult) {
        println()
        println("실행 결과")

        result.rounds.forEach { cars ->
            printCars(cars)
            println()
        }

        println("최종 우승자: ${result.winnerNames().joinToString(", ")}")
    }

    private fun printCars(cars: List<Car>) {
        cars.forEach { car ->
            println("${car.name.value} : ${"-".repeat(car.position)}")
        }
    }
}
