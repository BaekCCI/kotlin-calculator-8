package calculator

import java.math.BigDecimal

class Validator() {

    fun isNullOrBlank(input: String): Boolean {
        return input.isBlank()
    }

    fun validateCustomDelimiterFormat(input: String) {

        if (input.startsWith("//")) {
            require(input.contains("\\n"))
        }
    }

    fun validateCustomDelimiter(delimiter: String) {
        require(delimiter.isNotBlank())
    }

    fun validateParsedBody(parsedBody: List<String>) {
        val formattedBody = parsedBody.map { it.toBigDecimalOrNull() }
        require(formattedBody.all { it != null })
        require(formattedBody.all { it!! > BigDecimal.ZERO })
    }
}