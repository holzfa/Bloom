package io.holzfa.bloom.debug.parser

import io.holzfa.bloom.lexer.Lexer
import io.holzfa.bloom.messages.Message
import io.holzfa.bloom.messages.MessageBag
import io.holzfa.bloom.parser.builtin.Parser
import io.holzfa.bloom.debug.addons.Addons
import io.holzfa.bloom.lexer.builtin.VuraLexerHandler
import io.holzfa.bloom.parser.builtin.builtin.rules.VuraParserHandler
import io.holzfa.bloom.entityTree.EntityTree
import java.io.Serializable

class ParseResult(
    val source: String,
    val tree: EntityTree?,
    val messages: List<Message<Serializable>>,
    /** Set when the lexer or parser threw, `root` is null in that case */
    val failure: String?
) {
    private val views = HashMap<List<Boolean>, ParseView>()

    /** One instance per overlay configuration, so the editor redraws when a setting changes */
    val view: ParseView
        get() = views.getOrPut(Addons.all.flatMap { it.editorSettings }.map { it.enabled }) { ParseView(this) }
}

fun runParse(source: String, filePath: String): ParseResult {
    val bag = MessageBag()

    return try {
        val lexer = Lexer(bag)
        VuraLexerHandler.register(lexer)

        val parser = Parser(bag)
        VuraParserHandler.register(parser)

        val tree = parser.parse(lexer.tokenize(source), filePath)
        ParseResult(source, tree, bag.state.messages.toList(), null)
    } catch (e: Throwable) {
        ParseResult(source, null, bag.state.messages.toList(), "${e::class.simpleName}: ${e.message}")
    }
}
