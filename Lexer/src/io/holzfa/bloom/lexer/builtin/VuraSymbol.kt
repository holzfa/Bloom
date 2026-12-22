package io.holzfa.bloom.lexer.builtin

import io.holzfa.bloom.lexer.Lexer
import io.holzfa.bloom.lexer.LexerReader
import io.holzfa.bloom.lexer.LexerRule
import io.holzfa.bloom.TextPos
import io.holzfa.bloom.lexer.Token
import io.holzfa.bloom.Vec2
import io.holzfa.bloom.lexer.builtin.tokentypes.symbols

internal class SymbolRule(override val lexer: Lexer) : LexerRule {
    override fun tryMatch(reader: LexerReader): Token? {
        // Longest match first, only the matched length is consumed
        for (length in 3 downTo 1) {
            val text = buildString {
                for (i in 0 until length) append(reader.peek(i))
            }

            val type = symbols[text] ?: continue

            val pos = Vec2(reader.line, reader.column)
            for (i in 1..length) reader.advance()

            return Token(type, text, TextPos.fromStart(pos, length))
        }

        return null
    }
}
