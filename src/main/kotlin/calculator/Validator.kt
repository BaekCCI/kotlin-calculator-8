package calculator

import java.math.BigDecimal

class Validator() {

    fun isNullOrBlank(input: String): Boolean {
        return input.isBlank()
    }

    //커스텀구분자 선언 형식 검사
    fun validateCustomDelimiterFormat(input: String) {

        if (input.startsWith("//")) {
            require(input.contains("\\n"))
        }
    }

    //"//"와 "\n" 사이가 비어있는 지 검사
    fun validateCustomDelimiter(delimiter: String) {
        require(delimiter.isNotBlank())
    }

    //본문 입력 형식 및 값 검사
    fun validateParsedBody(parsedBody: List<String>) {
        val formattedBody = parsedBody.map { it.toBigDecimalOrNull() }
        require(formattedBody.all { it != null })
        require(formattedBody.all { it!! > BigDecimal.ZERO })
    }
}