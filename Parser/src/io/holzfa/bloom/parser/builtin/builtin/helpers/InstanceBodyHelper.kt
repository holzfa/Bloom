package io.holzfa.bloom.parser.builtin.builtin.helpers

import io.holzfa.bloom.parser.builtin.Parser
import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.lexer.builtin.tokentypes.SymbolTokenType
import io.holzfa.bloom.entityTree.EntityList
import io.holzfa.bloom.entityTree.EntityTreeBuilder

fun parseInstanceBody(reader: ParserReader, parser: Parser, builder: EntityTreeBuilder): EntityList? {
    return if (reader.hope(SymbolTokenType.BraceOpen) != null) {
        parser.requestDeclarationsUntil(reader, builder) { reader.hope(SymbolTokenType.BraceClose) != null }
    } else {
        null
    }
}