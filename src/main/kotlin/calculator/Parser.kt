package calculator

import java.math.BigDecimal

class Parser(val validator: Validator) {

    fun parse(input: String): ParseResult {

        val (declaration, body) = splitDeclarationAndBody(input)

        val delimiters = defineDelimiters(declaration)
        val numbers = getNumbers(body, delimiters)

        return ParseResult(
            delimiters = delimiters,
            numbers = numbers
        )
    }

    fun splitDeclarationAndBody(input: String): Pair<String, String> {

        validator.validateCustomDelimiterFormat(input)

        if (!input.startsWith("//")) return Pair("", input)

        val endIdx = input.indexOf("\\n")
        val customDelimiters = input.substring(2, endIdx)

        validator.validateCustomDelimiter(customDelimiters)

        return Pair(customDelimiters, input.substring(endIdx + 2))

    }

    fun defineDelimiters(declaration: String): Set<Char> {
        val delimiters = mutableSetOf(',', ':')

        if (declaration.isBlank()) return delimiters

        val cleanedDeclaration = declaration.replace(" ", "")

        cleanedDeclaration.forEach { ch ->
            delimiters.add(ch)
        }

        return delimiters
    }

    fun getNumbers(body: String, delimiters: Set<Char>): List<BigDecimal> {
        if (validator.isNullOrBlank(body)) return emptyList()

        val regex = delimiters.joinToString("|") { Regex.escape(it.toString()) }.toRegex()
        val parsedBody = body.split(regex)

        validator.validateParsedBody(parsedBody)
        return parsedBody.map { it.toBigDecimal() }
    }
}