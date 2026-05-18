package racingcar.domain

fun interface MovingStrategy {
    fun shouldMove(): Boolean
}
