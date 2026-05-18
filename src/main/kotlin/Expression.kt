sealed interface Expression

data class NumberLiteral(
    val value: Double
) : Expression

data class StringLiteral(
    val value: String
) : Expression

data class BooleanLiteral(
    val value: Boolean
) : Expression

data class Variable(
    val parts: List<String>
) : Expression

data class BinaryExpression(
    val left: Expression,
    val operator: String,
    val right: Expression
) : Expression