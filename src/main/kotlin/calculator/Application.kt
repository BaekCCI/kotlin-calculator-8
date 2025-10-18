package calculator

fun main() {
    val validator = Validator()

    val parser = Parser(validator)

    InputView.displayInputGuide()
    val input = InputView.getString()

    if (validator.isNullOrBlank(input)) {
        OutputView.displayResult(0f)
        return
    }
    val parseResult = parser.parse(input)

    if (parseResult.numbers.isEmpty()) {
        OutputView.displayResult(0f)
        return
    }
}