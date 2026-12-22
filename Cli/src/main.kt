package io.holzfa.bloom

import Lexer
import MessageBag
import Parser
import Severity
import builtin.SymbolTableBuilder
import builtin.VuraLexerHandler
import builtin.rules.VuraParserHandler
import io.holzfa.clui.parser.ifSet
import io.holzfa.clui.terminal.style.Style
import io.holzfa.clui.terminal.style.Styles
import io.holzfa.clui.terminal.style.colors.Colors
import java.io.File

fun main(args: Array<String>) = with(Bloom.terminal) {
    Bloom.parse(args)

    if (Bloom.help.isSet || !Bloom.anySet()) {
        println(Bloom.helpMessage)
        return@with
    }

    val good = Style(Styles.Bold, Colors.Green)
    val bad = Style(Styles.Bold, Colors.Red)
    Bloom.compile.ifSet {
        val bag = MessageBag()

        val lexer = Lexer(bag)
        val parser = Parser(bag)
        val symbolBuilder = SymbolTableBuilder(bag)

        VuraLexerHandler.register(lexer)
        VuraParserHandler.register(parser)

        for (file in it) {
            try {
                val tokens = lexer.tokenize(File(file).readText())
                val astTree = parser.parse(tokens, file)
                val table = symbolBuilder.build(astTree)

                println(good.use("Finished compiling: $file!"))
            } catch (e: Exception) {
                for (m in bag.state.messages) {
                    println(when (m.severity) {
                        Severity.Error -> red(m.toString())
                        Severity.Warning -> yellow(m.toString())
                        else -> m.toString()
                    })
                }

                println(bad.use("Failed compiling: $file"))
                println(bad.use("Error: ${e.message}"))
            }
        }
    }
}
