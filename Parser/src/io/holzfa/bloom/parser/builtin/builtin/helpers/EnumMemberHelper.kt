package io.holzfa.bloom.parser.builtin.builtin.helpers

import io.holzfa.bloom.parser.builtin.Parser
import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.EnumMemberData
import io.holzfa.bloom.lexer.builtin.tokentypes.SymbolTokenType
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTreeBuilder

fun parseEnumMember(reader: ParserReader, parser: Parser, builder: EntityTreeBuilder): EntityId? {
    val start = reader.currentPos
    val name = parseString(reader) ?: return null

    var vals: MutableList<EntityId>? = null
    if (reader.hope(SymbolTokenType.ParenthesisOpen) != null) {
        vals = mutableListOf()
        while (!reader.isAtEnd && reader.hope(SymbolTokenType.ParenthesisClose) == null) {
            val exprId = parser.requestExpression(reader, builder)
            if (exprId != null) vals.add(exprId)
        }
    }

    var init: EntityId? = null
    if (reader.hope(SymbolTokenType.Assign) != null) {
        init = parser.requestExpression(reader, builder)
    }

    return builder.add(
        EnumMemberData(
            name,
            vals,
            init,
            reader.range(start)
        )
    )
}