package racingcar.domain

class Car(val name: String, position: Int = 0) {
    var position: Int = position
        private set

    init {
        require(name.length <= MAX_NAME_LENGTH) { "자동차 이름은 ${MAX_NAME_LENGTH}자를 초과할 수 없습니다." }
    }

    fun move(condition: Boolean) {
        if (condition) position++
    }

    companion object {
        private const val MAX_NAME_LENGTH = 5
    }
}
