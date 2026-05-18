package racingcar.view

object InputView {
    private const val NAME_DELIMITER = ","

    fun readCarNames(): List<String> {
        println("경주할 자동차 이름을 입력하세요(이름은 쉼표(,)를 기준으로 구분).")
        return readln()
            .split(NAME_DELIMITER)
            .map { it.trim() }
    }

    fun readRoundCount(): Int {
        println("시도할 횟수는 몇 회인가요?")
        val input = readln().trim()
        return input.toIntOrNull()
            ?: throw IllegalArgumentException("시도 횟수는 정수여야 합니다: $input")
    }
}
