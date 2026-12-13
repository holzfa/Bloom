package io.holzfa.bloom

import I32Type
import IntConst
import Lexer
import Load
import MessageBag
import ModuleBuilder
import Parser
import Return
import Store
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

        val file = "/home/fabio/Projects/Kotlin/Bloom/Cli/src/test.vu"
        val tokens = lexer.tokenize(File(file).readText())
        val astTree = parser.parse(tokens, file)
        val table = symbolBuilder.build(astTree)
    } catch (e: Exception) {
        for (m in bag.state.messages) {
            println(m)
        }
        println("Error: ${e.message}")
    }
}