package io.holzfa.bloom.parser.builtin.builtin.helpers

import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.lexer.builtin.tokentypes.SymbolTokenType

fun ParserReader.hasNewlineBefore(): Boolean {
    var offset = 0
    while (state.rawCursor + offset < rawTokens.size) {
        val token = rawTokens[state.rawCursor + offset++]
        if (token.type == SymbolTokenType.Semicolon) return true
        if (!filteredTypes.contains(token.type)) return false
        if (token.value.contains('\n')) return true
    }
    return false
}