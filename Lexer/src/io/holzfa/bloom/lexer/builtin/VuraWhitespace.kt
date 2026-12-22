package io.holzfa.bloom.lexer.builtin

import io.holzfa.bloom.lexer.Lexer
import io.holzfa.bloom.lexer.LexerReader
import io.holzfa.bloom.lexer.LexerRule
import io.holzfa.bloom.TextPos
import io.holzfa.bloom.lexer.Token
import io.holzfa.bloom.Vec2
import io.holzfa.bloom.lexer.builtin.tokentypes.VuraTokenType

class WhitespaceRule(override val lexer: Lexer) : LexerRule {
    override fun tryMatch(reader: LexerReader): Token? {
        if (!reader.peek().isWhitespace()) return null
        val start = reader.cursor
        val pos = Vec2(reader.line, reader.column)

        while (!reader.isAtEnd) {
            if (reader.peek().isWhitespace()) reader.advance()
            else break
        }

        return Token(
            VuraTokenType.Whitespace,
            reader.substring(start, reader.cursor),
            TextPos.fromStart(pos, reader.cursor - start)
        )
    }
}