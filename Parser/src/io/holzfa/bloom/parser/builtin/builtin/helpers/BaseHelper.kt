package io.holzfa.bloom.parser.builtin.builtin.helpers

import io.holzfa.bloom.parser.builtin.Parser
import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.parser.builtin.builtin.nodes.ImplementationData
import io.holzfa.bloom.lexer.builtin.tokentypes.SymbolTokenType
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityList
import io.holzfa.bloom.entityTree.EntityTreeBuilder

fun parseBase(reader: ParserReader, parser: Parser, builder: EntityTreeBuilder): EntityId? {
    val start = reader.currentPos

    val type = parseType(reader, builder) ?: return null
    var params: MutableList<EntityId>? = null
    if (reader.hope(SymbolTokenType.ParenthesisOpen) != null) {
        params = mutableListOf()
        while (!reader.isAtEnd && reader.hope(SymbolTokenType.ParenthesisClose) == null) {
            val param = parser.requestExpression(reader, builder)
            if (param != null) params.add(param)
        }
    }

    return builder.add(ImplementationData(type, params, reader.range(start)))
}

fun parseBases(reader: ParserReader, parser: Parser, builder: EntityTreeBuilder): EntityList? {
    if (reader.hope(SymbolTokenType.Colon) != null) {
        return parseList(reader) { parseBase(reader, parser, builder) }
    }

    return null
}