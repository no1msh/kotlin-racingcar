class Game(private val randomNumberGenerator: RandomNumberGenerator = DefaultRandomNumberGenerator()) {
    fun run() {
        val names = readCarNames()
        val attempts = readAttempts()

        val cars = Cars(names)

        println()
        repeat(attempts) {
            val randomNumbers = names.map { randomNumberGenerator.generate() }
            cars.moveAllCars(randomNumbers)
            cars.printStatus()
            println()
        }

        println("최종 우승자: ${cars.getWinners()}")
    }

    private fun readCarNames(): List<String> {
        println("경주할 자동차 이름을 입력하세요(이름은 쉼표(,)를 기준으로 구분).")
        return readln()
            .split(",")
            .map { it.trim() }
    }

    private fun readAttempts(): Int {
        println("시도할 횟수는 몇 회인가요?")
        return readln().toInt()
    }
}
