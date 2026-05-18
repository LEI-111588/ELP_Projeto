class JsonParser(
    private val text: String
) {

    private var pos = 0

    fun parse(): Any? {
        skipSpaces()
        val value = parseValue()
        skipSpaces()
        return value
    }

    private fun parseValue(): Any? {
        skipSpaces()

        return when {
            peek() == '{' -> parseObject()
            peek() == '[' -> parseArray()
            peek() == '"' -> parseString()
            peek()?.isDigit() == true || peek() == '-' -> parseNumber()

            startsWith("true") -> {
                pos += 4
                true
            }

            startsWith("false") -> {
                pos += 5
                false
            }

            startsWith("null") -> {
                pos += 4
                null
            }

            else -> error("Invalid JSON value at position $pos")
        }
    }

    private fun parseObject(): Map<String, Any?> {
        val map = mutableMapOf<String, Any?>()

        consume('{')
        skipSpaces()

        if (peek() == '}') {
            consume('}')
            return map
        }

        while (true) {
            val key = parseString()

            skipSpaces()
            consume(':')

            val value = parseValue()
            map[key] = value

            skipSpaces()

            when (peek()) {
                ',' -> consume(',')

                '}' -> {
                    consume('}')
                    return map
                }

                else -> error("Expected ',' or '}' at position $pos")
            }
        }
    }

    private fun parseArray(): List<Any?> {
        val list = mutableListOf<Any?>()

        consume('[')
        skipSpaces()

        if (peek() == ']') {
            consume(']')
            return list
        }

        while (true) {
            list.add(parseValue())

            skipSpaces()

            when (peek()) {
                ',' -> consume(',')

                ']' -> {
                    consume(']')
                    return list
                }

                else -> error("Expected ',' or ']' at position $pos")
            }
        }
    }

    private fun parseString(): String {
        consume('"')

        val result = StringBuilder()

        while (peek() != '"') {
            if (peek() == null) {
                error("Unclosed string at position $pos")
            }

            result.append(peek())
            pos++
        }

        consume('"')

        return result.toString()
    }

    private fun parseNumber(): Double {
        val start = pos

        if (peek() == '-') {
            pos++
        }

        while (peek()?.isDigit() == true) {
            pos++
        }

        if (peek() == '.') {
            pos++

            while (peek()?.isDigit() == true) {
                pos++
            }
        }

        return text.substring(start, pos).toDouble()
    }

    private fun consume(char: Char) {
        skipSpaces()

        if (peek() != char) {
            error("Expected '$char' at position $pos")
        }

        pos++
    }

    private fun peek(): Char? {
        return if (pos < text.length) text[pos] else null
    }

    private fun startsWith(value: String): Boolean {
        return text.startsWith(value, pos)
    }

    private fun skipSpaces() {
        while (peek()?.isWhitespace() == true) {
            pos++
        }
    }
}