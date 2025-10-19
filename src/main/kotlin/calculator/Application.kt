package calculator

import java.math.BigDecimal

fun main() {
    val validator = Validator()
    val parser = Parser(validator)
    val calculator = Calculator()

    InputView.displayInputGuide()
    val input = InputView.getString()

    if (validator.isNullOrBlank(input)) {
        OutputView.displayResult(BigDecimal.ZERO)
        return
    }
    val numbers = parser.getNumbers(input)

    if (numbers.isEmpty()) {
        OutputView.displayResult(BigDecimal.ZERO)
        return
    }
    val result = calculator.add(numbers)
    OutputView.displayResult(result)
}