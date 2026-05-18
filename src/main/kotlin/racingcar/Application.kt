package racingcar

import racingcar.domain.Cars
import racingcar.domain.RacingGame
import racingcar.domain.RandomMovingStrategy
import racingcar.view.InputView
import racingcar.view.OutputView

fun main() {
    val names = InputView.readCarNames()
    val rounds = InputView.readRoundCount()

    val game =
        RacingGame(
            initialCars = Cars.of(names),
            totalRounds = rounds,
            strategy = RandomMovingStrategy(),
        )

    OutputView.printResultHeader()
    game.start { cars -> OutputView.printCars(cars) }
    OutputView.printWinners(game.winners())
}
