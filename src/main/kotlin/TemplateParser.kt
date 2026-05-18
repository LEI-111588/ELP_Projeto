import org.antlr.v4.runtime.CharStreams
import org.antlr.v4.runtime.CommonTokenStream

fun parseTemplate(text: String): List<Instruction> {
    val lexer = GrammarLexer(CharStreams.fromString(text))
    val parser = GrammarParser(CommonTokenStream(lexer))

    val tree = parser.template()

    return tree.toAst()
}

fun GrammarParser.TemplateContext.toAst(): List<Instruction> {
    return this.item().mapNotNull { it.toAst() }
}

fun GrammarParser.ItemContext.toAst(): Instruction? {
    return when {
        this.text() != null -> {
            TextNode(this.text().text)
        }

        this.simpleCommand() != null -> {
            this.simpleCommand().toAst()
        }

        this.whenBlock() != null -> {
            this.whenBlock().toAst()
        }

        this.foreachBlock() != null -> {
            this.foreachBlock().toAst()
        }

        else -> null
    }
}

fun GrammarParser.SimpleCommandContext.toAst(): Instruction {
    return when {
        this.showCommand() != null -> {
            Show(
                this.showCommand().expression().toAst()
            )
        }

        this.saveCommand() != null -> {
            Save(
                this.saveCommand().ID().text,
                this.saveCommand().expression().toAst()
            )
        }

        else -> error("Unknown simple command")
    }
}

fun GrammarParser.WhenBlockContext.toAst(): Instruction {
    return When(
        this.whenCommand().expression().toAst(),
        this.item().mapNotNull { it.toAst() },
        this.otherwisePart()?.item()?.mapNotNull { it.toAst() }
    )
}

fun GrammarParser.ForeachBlockContext.toAst(): Instruction {
    return Foreach(
        this.foreachCommand().ID().text,
        this.foreachCommand().expression().toAst(),
        this.item().mapNotNull { it.toAst() }
    )
}

fun GrammarParser.ExpressionContext.toAst(): Expression {
    return this.comparison().toAst()
}

fun GrammarParser.ComparisonContext.toAst(): Expression {
    var result = this.additive(0).toAst()

    if (this.relOp() != null) {
        result = BinaryExpression(
            result,
            this.relOp().text,
            this.additive(1).toAst()
        )
    }

    return result
}

fun GrammarParser.AdditiveContext.toAst(): Expression {
    var result = this.multiplicative(0).toAst()

    for (i in 0 until this.addOp().size) {
        result = BinaryExpression(
            result,
            this.addOp(i).text,
            this.multiplicative(i + 1).toAst()
        )
    }

    return result
}

fun GrammarParser.MultiplicativeContext.toAst(): Expression {
    var result = this.primary(0).toAst()

    for (i in 0 until this.mulOp().size) {
        result = BinaryExpression(
            result,
            this.mulOp(i).text,
            this.primary(i + 1).toAst()
        )
    }

    return result
}

fun GrammarParser.PrimaryContext.toAst(): Expression {
    return when {
        this.NUMBER() != null -> {
            NumberLiteral(
                this.NUMBER().text.toDouble()
            )
        }

        this.STRING() != null -> {
            StringLiteral(
                this.STRING().text.removeSurrounding("\"")
            )
        }

        this.BOOLEAN() != null -> {
            BooleanLiteral(
                this.BOOLEAN().text == "true"
            )
        }

        this.variable() != null -> {
            this.variable().toAst()
        }

        this.expression() != null -> {
            this.expression().toAst()
        }

        else -> error("Invalid expression")
    }
}

fun GrammarParser.VariableContext.toAst(): Expression {
    return Variable(
        this.ID().map { it.text }
    )
}