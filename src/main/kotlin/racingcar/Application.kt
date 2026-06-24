package racingcar

import racingcar.domain.RacingGame
import racingcar.view.InputView
import racingcar.view.ResultView
import kotlin.random.Random

fun main() {
    val inputView = InputView()
    val resultView = ResultView()

    val carNames = inputView.getCarNames()
    val attempts = inputView.getAttempts()

    val game = RacingGame(carNames, attempts)
    val result = game.race { Random.nextInt(10) >= 4 }

    resultView.printResultHeader()
    result.rounds.forEach { resultView.printRound(it) }
    resultView.printWinners(result.winnerNames)
}
