package calculator

class Parser(val validator: Validator) {

    fun parse(input: String): ParseResult {


        val (declaration, body) = splitDeclarationAndBody(input)


        val delimiters = defineDelimiters(declaration)

        return ParseResult(
            delimiters = delimiters,
            numbers = emptyList()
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
}