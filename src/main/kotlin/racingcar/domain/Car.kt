package racingcar.domain

data class Car(
    val name: CarName,
    val position: Int = INITIAL_POSITION,
) {
    fun moveIf(canMove: Boolean): Car {
        if (!canMove) {
            return this
        }
        return copy(position = position + MOVE_DISTANCE)
    }

    companion object {
        private const val INITIAL_POSITION = 0
        private const val MOVE_DISTANCE = 1
    }
}
