package racingcar.view

import racingcar.domain.RoundSnapshot

class ResultView {
    fun printResultHeader() {
        println("실행 결과")
    }

    fun printRound(round: RoundSnapshot) {
        round.carSnapshots.forEach { car ->
            println("${car.name} : ${"-".repeat(car.position)}")
        }
        println()
    }

    fun printWinners(winnerNames: List<String>) {
        println("최종 우승자: ${winnerNames.joinToString(", ")}")
    }
}
