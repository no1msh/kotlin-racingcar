package racingcar.domain

class Cars(val values: List<Car>) {
    init {
        require(values.isNotEmpty()) { "자동차는 최소 1대 이상이어야 합니다." }
        val duplicated = values.groupingBy { it.name }.eachCount().filterValues { it > 1 }.keys
        require(duplicated.isEmpty()) { "중복된 자동차 이름이 있습니다: $duplicated" }
    }

    fun moveAll(strategy: MovingStrategy): Cars = Cars(values.map { it.move(strategy) })

    fun winners(): List<Car> {
        val maxPosition = values.maxOf { it.position }
        return values.filter { it.isAt(maxPosition) }
    }

    companion object {
        fun of(names: List<String>): Cars = Cars(names.map { Car(it) })
    }
}
