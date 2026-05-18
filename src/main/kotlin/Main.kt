import java.io.File

fun main(args: Array<String>) {

    if (args.size != 3) {
        println("Usage: flowtemplate <template-file> <input-json-file> <output-file>")
        return
    }

    val templateText =
        File(args[0]).readText()

    val jsonText =
        File(args[1]).readText()

    val parsedJson =
        JsonParser(jsonText).parse()

    if(parsedJson !is Map<*, *>) {
        error("JSON root must be an object")
    }

    val input =
        parsedJson.entries.associate {
            it.key.toString() to it.value
        }

    val instructions =
        parseTemplate(templateText)

    val output =
        Interpreter(
            instructions,
            input
        ).run()

    File(args[2]).writeText(output)

    println("Template processed successfully.")
}