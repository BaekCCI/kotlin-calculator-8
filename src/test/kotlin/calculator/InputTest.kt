package calculator

import camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest
import camp.nextstep.edu.missionutils.test.NsTest
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.BDDAssumptions.given
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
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


    override fun runMain() {
        main()
    }
}