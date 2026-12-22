package io.holzfa.bloom.lexer.builtin

import io.holzfa.bloom.lexer.Lexer
import io.holzfa.bloom.lexer.LexerReader
import io.holzfa.bloom.lexer.LexerRule
import io.holzfa.bloom.TextPos
import io.holzfa.bloom.lexer.Token
import io.holzfa.bloom.Vec2
import io.holzfa.bloom.lexer.builtin.tokentypes.VuraTokenType

class CommentRule(override val lexer: Lexer) : LexerRule {
    override fun tryMatch(reader: LexerReader): Token? {
        if (reader.peek() != '/') return null

        val isDoc = reader.peek(1) == '*' && reader.peek(2) == '/'
        val isMultiline = reader.peek(1) == '*'

        val start = reader.cursor
        val pos = Vec2(reader.line, reader.column)

        val prefixLength = if (isDoc) 3 else 2
        for (i in 1..prefixLength) reader.advance()

        if (isMultiline || isDoc) {
            var closed = false
            while (!reader.isAtEnd) {
                if (isDoc && reader.peek() == '/' && reader.peek(1) == '*' && reader.peek(2) == '/') {
                    for (i in 1..3) reader.advance()
                    closed = true
                    break
                }
                if (isMultiline && reader.peek() == '*' && reader.peek(1) == '/') {
                    for (i in 1..2) reader.advance()
                    closed = true
                    break
                }
                reader.advance()
            }

            if (!closed) {
                lexer.doError("Comment was cut off by end of file", TextPos.fromStart(pos, reader.cursor - start))
            }
        } else {
            // The newline is left for the whitespace rule
            while (!reader.isAtEnd && reader.peek() != '\n') reader.advance()
        }

        val type = if (isDoc) VuraTokenType.Documentation
        else VuraTokenType.Comment

        return Token(
            type,
            reader.substring(start, reader.cursor),
            TextPos.fromStart(pos, reader.cursor - start)
        )
    }
}