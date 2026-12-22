package io.holzfa.bloom.parser.builtin.builtin.helpers

import io.holzfa.bloom.parser.builtin.Parser
import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.parser.builtin.builtin.nodes.BlockData
import io.holzfa.bloom.lexer.builtin.tokentypes.SymbolTokenType
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTreeBuilder

fun parseBlock(reader: ParserReader, parser: Parser, builder: EntityTreeBuilder, bracedOnly: Boolean = false, skipBlockStart: Boolean = false): EntityId? {
    val start = reader.currentPos

    val statements = if (reader.hope(SymbolTokenType.BraceOpen) != null) {
         parser.requestStatementsUntil(reader, builder) { reader.hope(SymbolTokenType.BraceClose) != null }
    } else if ((skipBlockStart || reader.hope(SymbolTokenType.BlockStart) != null) && !bracedOnly) {
        listOf(parser.requestStatement(reader, builder) ?: return null)
    } else {
        return null
    }

    return builder.add(BlockData(statements, reader.range(start)))
}