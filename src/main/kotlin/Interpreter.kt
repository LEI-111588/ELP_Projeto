class Interpreter(
    private val instructions: List<Instruction>,
    private val input: Map<String, Any?>
) {

    private val variables = mutableMapOf<String, Any?>()

    fun run(): String {
        val output = StringBuilder()

        instructions.forEach {
            execute(it, output)
        }

        return output.toString()
    }

    private fun execute(
        instruction: Instruction,
        output: StringBuilder
    ) {
        when (instruction) {

            is TextNode -> {
                output.append(instruction.text)
            }

            is Show -> {
                output.append(valueToText(eval(instruction.expression)))
            }

            is Save -> {
                variables[instruction.name] = eval(instruction.expression)
            }

            is When -> {
                val condition = eval(instruction.condition)

                if (isTrue(condition)) {
                    instruction.body.forEach {
                        execute(it, output)
                    }
                } else {
                    instruction.otherwiseBody?.forEach {
                        execute(it, output)
                    }
                }
            }

            is Foreach -> {
                val collection = eval(instruction.collection)

                if (collection !is List<*>) {
                    error("Foreach expected a JSON array")
                }

                for (item in collection) {
                    variables[instruction.variable] = item

                    instruction.body.forEach {
                        execute(it, output)
                    }
                }
            }
        }
    }

    private fun eval(expression: Expression): Any? {
        return when (expression) {

            is NumberLiteral -> expression.value

            is StringLiteral -> expression.value

            is BooleanLiteral -> expression.value

            is Variable -> resolveVariable(expression.parts)

            is BinaryExpression -> {
                val left = eval(expression.left)
                val right = eval(expression.right)

                evalBinary(left, expression.operator, right)
            }
        }
    }

    private fun evalBinary(
        left: Any?,
        operator: String,
        right: Any?
    ): Any {
        return when (operator) {

            "+" -> toNumber(left) + toNumber(right)
            "-" -> toNumber(left) - toNumber(right)
            "*" -> toNumber(left) * toNumber(right)

            "/" -> {
                val divisor = toNumber(right)

                if (divisor == 0.0) {
                    error("Division by zero")
                }

                toNumber(left) / divisor
            }

            ">" -> toNumber(left) > toNumber(right)
            "<" -> toNumber(left) < toNumber(right)
            ">=" -> toNumber(left) >= toNumber(right)
            "<=" -> toNumber(left) <= toNumber(right)

            "==" -> left == right
            "!=" -> left != right

            else -> error("Unknown operator: $operator")
        }
    }

    private fun resolveVariable(parts: List<String>): Any? {
        var current: Any? =
            if (variables.containsKey(parts.first())) {
                variables[parts.first()]
            } else {
                input[parts.first()]
            }

        for (part in parts.drop(1)) {
            current = when (current) {
                is Map<*, *> -> current[part]
                else -> error("Cannot access property '$part'")
            }
        }

        return current
    }

    private fun toNumber(value: Any?): Double {
        return when (value) {
            is Int -> value.toDouble()
            is Double -> value
            is Float -> value.toDouble()
            is Long -> value.toDouble()
            else -> error("Expected number but found $value")
        }
    }

    private fun isTrue(value: Any?): Boolean {
        return when (value) {
            is Boolean -> value
            is Number -> value.toDouble() != 0.0
            else -> value != null
        }
    }

    private fun valueToText(value: Any?): String {
        return when (value) {
            null -> ""

            is Double -> {
                if (value % 1 == 0.0) {
                    value.toInt().toString()
                } else {
                    value.toString()
                }
            }

            else -> value.toString()
        }
    }
}