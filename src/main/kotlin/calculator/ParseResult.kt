package calculator

data class ParseResult(
    val delimiters: Set<Char>,
    val numbers: List<Float>
)
