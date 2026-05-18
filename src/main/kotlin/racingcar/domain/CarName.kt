package racingcar.domain

@JvmInline
value class CarName(val value: String) {
    init {
        require(value.isNotBlank()) { "자동차 이름은 비어 있을 수 없습니다." }
        require(value.length <= MAX_LENGTH) {
            "자동차 이름은 ${MAX_LENGTH}자를 초과할 수 없습니다: $value"
        }
    }

    override fun toString(): String = value

    companion object {
        const val MAX_LENGTH = 5
    }
}
