package io.holzfa.bloom.lexer.builtin.tokentypes

import io.holzfa.bloom.lexer.TokenType

enum class VuraTokenType: TokenType {
    Comment,
    Documentation,
    Whitespace,
    Identifier
}