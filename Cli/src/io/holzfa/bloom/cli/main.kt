package io.holzfa.bloom.io.holzfa.bloom.cli

import io.holzfa.bloom.lexer.Lexer
import io.holzfa.bloom.messages.MessageBag
import io.holzfa.bloom.parser.builtin.Parser
import io.holzfa.bloom.messages.Severity
import io.holzfa.bloom.analyser.builtin.SymbolTableBuilder
import io.holzfa.bloom.lexer.builtin.VuraLexerHandler
import io.holzfa.bloom.parser.builtin.builtin.rules.VuraParserHandler
import io.holzfa.bloom.codegen.CodeGenerator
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
        val codeGen = CodeGenerator()

        VuraLexerHandler.register(lexer)
        VuraParserHandler.register(parser)

        for (file in it) {
            try {
                val tokens = lexer.tokenize(File(file).readText())
                val tree = parser.parse(tokens, file)
                val table = symbolBuilder.build(tree)
                val code = codeGen.walk(tree)

                println(good.use("Finished compiling: $file!"))
                println(code)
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
