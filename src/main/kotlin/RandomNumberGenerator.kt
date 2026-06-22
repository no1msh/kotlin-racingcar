fun interface RandomNumberGenerator {
    fun generate(): Int
}

class DefaultRandomNumberGenerator : RandomNumberGenerator {
    override fun generate(): Int = (0..9).random()
}
