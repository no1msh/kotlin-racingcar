package racingcar.domain

@JvmInline
value class AttemptCount(
    val value: Int,
) {
    init {
        require(value > 0) { "시도 횟수는 1 이상이어야 합니다." }
    }
}
