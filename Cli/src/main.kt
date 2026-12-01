package io.holzfa.bloom

import Lexer
import MessageBag
import Parser
import builtin.DebugAstPrinter
import builtin.SymbolTableBuilder
import builtin.VuraLexerHandler
import builtin.rules.VuraParserHandler
import java.io.File

fun main() {
    val bag = MessageBag()

    try {
        val lexer = Lexer(bag)
        VuraLexerHandler.register(lexer)

        val parser = Parser(bag)
        VuraParserHandler.register(parser)

        val symbolBuilder = SymbolTableBuilder(bag)

        val file = "/home/holzfa/Projects/Kotlin/Bloom/Cli/src/test.vu"
        val tokens = lexer.tokenize(File(file).readText())
        val fileNode = parser.parse(tokens, file)
        val table = symbolBuilder.build(fileNode.declarations)
        println(table)
    } catch (e: Exception) {
        for (m in bag.state.messages) {
            println(m)
        }
        println("Error: ${e.message}")
    }
}