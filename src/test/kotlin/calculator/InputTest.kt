package calculator

import camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest
import camp.nextstep.edu.missionutils.test.NsTest
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.BDDAssumptions.given
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import org.junit.jupiter.params.provider.EmptySource
import org.junit.jupiter.params.provider.NullAndEmptySource
import org.junit.jupiter.params.provider.NullSource
import org.junit.jupiter.params.provider.ValueSource

class InputTest : NsTest() {


    @ParameterizedTest(name = "입력: \"{0}\" -> 출력: \"결과 : 0\"")
    @ValueSource(strings = ["\n", " ", "    "])
    fun `빈 문자열 또는 공백 입력 테스트`(given: String) {
        assertSimpleTest {
            run(given)
            assertThat(output()).describedAs("입력: \"$given\"")
                .contains("결과 : 0")
        }
    }

    @ParameterizedTest(name = "입력: \"{0}\" -> 구분자: {1}")
    @CsvSource(value = ["1,2:3 | ,:", "//;\\n1;2;3 | ,:;", "//!@*\\n1*2*3 | ,:!@*"], delimiter = '|')
    fun `커스텀 구분자 추출 테스트`(given: String, expected: String) {
        val parser = Parser(Validator())
        val delimiters = parser.defineDelimiters(given)
        val expectedSet = expected.toSet()

        assertThat(delimiters).describedAs("입력: \"$given\"")
            .containsExactlyInAnyOrderElementsOf(expectedSet)
    }

    @ParameterizedTest(name = "입력: \"{0}\" -> IllegalArgumentException")
    @ValueSource(strings = ["//&1,2,3", "//&\\1,2,3", "//&n1,2,3"])
    fun `커스텀 구분자 선언 형식이 올바르지 않으면 에러`(given: String) {
        val parser = Parser(Validator())

        assertThrows<IllegalArgumentException> {
            parser.defineDelimiters(given)
        }

    }

    @ParameterizedTest(name = "입력: \"{0}\" -> IllegalArgumentException")
    @ValueSource(strings = ["//\\n1,2,3", "// \\1,2,3"])
    fun `커스텀 구분자 선언 시 구분자가 공백이면 에러`(given: String) {
        val parser = Parser(Validator())

        assertThrows<IllegalArgumentException> {
            parser.defineDelimiters(given)
        }
    }


    override fun runMain() {
        main()
    }
}