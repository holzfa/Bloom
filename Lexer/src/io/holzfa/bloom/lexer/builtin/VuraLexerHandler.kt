package io.holzfa.bloom.lexer.builtin

import io.holzfa.bloom.lexer.Lexer
import io.holzfa.bloom.lexer.LexerRule

object VuraLexerHandler {
    fun register(lexer: Lexer) {
        for (rule in rules(lexer)) {
            lexer.registerRule(rule)
        }
    }

    val rules: (lexer: Lexer) -> List<LexerRule> = {
        listOf(
            WhitespaceRule(it),
            CommentRule(it),
            IdentifierOrKeywordRule(it),
            SymbolRule(it),
            NumberRule(it),
            StringOrCharRule(it),
        )
    }
}