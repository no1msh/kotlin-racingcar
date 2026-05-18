package racingcar

import racingcar.domain.AttemptCount
import racingcar.domain.Cars
import racingcar.domain.RacingGame
import racingcar.domain.RandomMoveStrategy
import racingcar.view.InputView
import racingcar.view.OutputView

fun main() {
    val carNames = InputView.readCarNames()
    val attemptCount = AttemptCount(InputView.readAttemptCount())

    val racingGame =
        RacingGame(
            cars = Cars.from(carNames),
            attemptCount = attemptCount,
            moveStrategy = RandomMoveStrategy(),
        )

    OutputView.printResult(racingGame.play())
}
