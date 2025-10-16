package calculator

class Parser(val validator: Validator) {

    fun parse(input: String): ParseResult {

        val delimiters = defineDelimiters(input)

        return ParseResult(
            delimiters = delimiters,
            numbers = emptyList()
        )
    }


    fun defineDelimiters(input: String): Set<Char> {
        val delimiters = mutableSetOf(',', ':')

        validator.validateCustomDelimiterFormat(input)

        if (!input.startsWith("//")) return delimiters

        val endIdx = input.indexOf("\\n")
        val customDelimiters = input.substring(2, endIdx)

        validator.validateCustomDelimiter(customDelimiters)

        customDelimiters.forEach { ch ->
            delimiters.add(ch)
        }

        return delimiters
    }
}