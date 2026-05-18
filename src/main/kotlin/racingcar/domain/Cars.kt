package racingcar.domain

class Cars private constructor(
    cars: List<Car>,
) {
    private val values: List<Car> = cars.toList()

    fun all(): List<Car> = values.toList()

    fun move(moveStrategy: MoveStrategy): Cars {
        return Cars(values.map { car -> car.moveIf(moveStrategy.canMove()) })
    }

    fun winners(): List<Car> {
        val maxPosition = values.maxOf { car -> car.position }
        return values.filter { car -> car.position == maxPosition }
    }

    companion object {
        fun from(names: List<String>): Cars {
            require(names.isNotEmpty()) { "자동차 이름은 한 개 이상 입력해야 합니다." }

            return Cars(
                names.map { name ->
                    Car(CarName(name.trim()))
                },
            )
        }
    }
}
