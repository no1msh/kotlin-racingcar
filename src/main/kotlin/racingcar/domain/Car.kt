package racingcar.domain

data class Car(
    val name: CarName,
    val position: Int = 0,
) {
    fun move(strategy: MovingStrategy): Car = if (strategy.shouldMove()) copy(position = position + 1) else this

    fun isAt(target: Int): Boolean = position == target

    companion object {
        operator fun invoke(
            name: String,
            position: Int = 0,
        ): Car = Car(CarName(name), position)
    }
}
