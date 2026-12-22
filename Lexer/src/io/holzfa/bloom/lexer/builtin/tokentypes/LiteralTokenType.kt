package io.holzfa.bloom.lexer.builtin.tokentypes

import io.holzfa.bloom.lexer.TokenType

enum class LiteralTokenType: TokenType {
    UInt,
    Int,
    ULong,
    Long,
    Float,
    Double,

    String,
    Char
}