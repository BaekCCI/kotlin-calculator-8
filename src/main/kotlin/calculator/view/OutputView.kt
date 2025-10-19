package calculator.view

import java.math.BigDecimal

object OutputView {

    fun displayResult(result: BigDecimal) {
        println("결과 : ${formatResult(result)}")
    }

    private fun formatResult(result: BigDecimal): String {
        val cleanedResult = result.stripTrailingZeros()

        return if (cleanedResult.scale() <= 0) {
            cleanedResult.toBigInteger().toString()
        } else {
            cleanedResult.toString()
        }
    }
}