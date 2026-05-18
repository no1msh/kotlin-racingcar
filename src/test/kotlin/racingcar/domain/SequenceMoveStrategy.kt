package racingcar.domain

class SequenceMoveStrategy(
    decisions: List<Boolean>,
) : MoveStrategy {
    private val iterator = decisions.iterator()

    override fun canMove(): Boolean {
        require(iterator.hasNext()) { "준비된 이동 결과를 모두 사용했습니다." }
        return iterator.next()
    }
}
