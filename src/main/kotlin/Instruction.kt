sealed interface Instruction

data class TextNode(
    val text: String
) : Instruction

data class Show(
    val expression: Expression
) : Instruction

data class Save(
    val name: String,
    val expression: Expression
) : Instruction

data class When(
    val condition: Expression,
    val body: List<Instruction>,
    val otherwiseBody: List<Instruction>?
) : Instruction

data class Foreach(
    val variable: String,
    val collection: Expression,
    val body: List<Instruction>
) : Instruction