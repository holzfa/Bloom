package io.holzfa.bloom.lexer

import io.holzfa.bloom.messages.MessageBag
import io.holzfa.bloom.messages.MessageCollector
import io.holzfa.bloom.TextPos

class Lexer(bag: MessageBag = MessageBag()) : MessageCollector<TextPos>(bag, "io.holzfa.bloom.lexer.Lexer") {
    private val rules = mutableListOf<LexerRule>()

    fun registerRule(rule: LexerRule) {
        rules.add(rule)
    }

    fun tokenize(source: String): List<Token> {
        if (!rules.any()) {
            doError("No lexer rules were registered.", TextPos(-1, -1, 0))
            return listOf()
        }

        val tokens = mutableListOf<Token>()
        val reader = LexerReader(source, bag)

        while (!reader.isAtEnd) {
            var matched = false

            for (rule in rules) {
                val token = rule.tryMatch(reader)
                if (token != null) {
                    matched = true
                    tokens.add(token)
                    break
                }
            }

            if (!matched) {
                val range = TextPos(reader.line, reader.column, 1)
                val badChar = reader.advance()
                doError("Unknown character '$badChar'", range)
                tokens.add(Token(DefaultTokenTypes.Unknown, badChar.toString(), range))
            }
        }

        tokens.add(Token(DefaultTokenTypes.Eof, "", TextPos(reader.line, reader.column, 0)))
        return tokens
    }
}