class Car(val name: String) {
    var position: Int = 0
        private set

    init {
        require(name.length <= 5) { "자동차 이름은 5자 이하여야 합니다" }
        require(name.isNotEmpty()) { "자동차 이름은 비어있을 수 없습니다" }
    }

    fun moveIfPossible(randomNumber: Int) {
        if (randomNumber >= 4) {
            position++
        }
    }

    fun getStatus(): String {
        return "$name : " + "-".repeat(position)
    }
}
