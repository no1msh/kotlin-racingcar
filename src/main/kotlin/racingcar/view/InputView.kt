package racingcar.view

object InputView {
    fun readCarNames(): List<String> {
        println("경주할 자동차 이름을 입력하세요(이름은 쉼표(,)를 기준으로 구분).")
        return readln()
            .split(",")
            .map { name -> name.trim() }
    }

    fun readAttemptCount(): Int {
        println("시도할 횟수는 몇 회인가요?")
        return readln().trim().toIntOrNull()
            ?: throw IllegalArgumentException("시도 횟수는 숫자로 입력해야 합니다.")
    }
}
