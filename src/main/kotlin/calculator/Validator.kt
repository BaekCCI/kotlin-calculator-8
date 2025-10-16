package calculator

class Validator() {

    fun isNullOrBlank(input: String): Boolean {
        return input.isBlank()
    }

    fun validateCustomDelimiterFormat(input: String) {

        if(input.startsWith("//")){
            require(input.contains("\\n"))
        }
    }

    fun validateCustomDelimiter(delimiter: String){
        require(delimiter.isNotBlank())
    }
}