package calculator

import java.math.BigDecimal

data class ParseResult(
    val delimiters: Set<Char>,
    val numbers: List<BigDecimal>
)
