package calculator

import java.math.BigDecimal

fun main() {
    val validator = Validator()

    val parser = Parser(validator)

    InputView.displayInputGuide()
    val input = InputView.getString()

    if (validator.isNullOrBlank(input)) {
        OutputView.displayResult(BigDecimal.ZERO)
        return
    }
    val parseResult = parser.parse(input)

    if (parseResult.numbers.isEmpty()) {
        OutputView.displayResult(BigDecimal.ZERO)
        return
    }
}