package calculator

fun main() {
    val validator = Validator()

    InputView.displayInputGuide()
    val input = InputView.getString()

    if (validator.isNullOrBlank(input)) {
        OutputView.displayResult(0f)
        return
    }
}