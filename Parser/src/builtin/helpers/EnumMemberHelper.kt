package builtin.helpers

import Parser
import ParserReader
import builtin.nodes.declarations.EnumMemberData
import builtin.tokentypes.SymbolTokenType
import entityTree.EntityId
import entityTree.EntityTreeBuilder

fun parseEnumMember(reader: ParserReader, parser: Parser, builder: EntityTreeBuilder): EntityId? {
    val start = reader.currentPos
    val name = parseIdentifier(reader) ?: return null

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