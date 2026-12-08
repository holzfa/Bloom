package builtin.helpers

import Parser
import ParserReader
import builtin.nodes.ImplementationData
import builtin.tokentypes.SymbolTokenType
import entityTree.EntityId
import entityTree.EntityTreeBuilder

fun parseBase(reader: ParserReader, parser: Parser, builder: EntityTreeBuilder): ImplementationData? {
    val start = reader.currentPos

    val type = parseType(reader, builder) ?: return null
    if (reader.hope(SymbolTokenType.ParenthesisOpen) != null) {
        val params = mutableListOf<EntityId>()
        while (!reader.isAtEnd && reader.hope(SymbolTokenType.ParenthesisClose) == null) {
            val param = parser.requestExpression(reader, builder)
            if (param != null) params.add(param)
        }
        return ImplementationData(type, params, reader.range(start))
    } else {
        return ImplementationData(type, null, reader.range(start))
    }
}

fun parseBases(reader: ParserReader, parser: Parser, builder: EntityTreeBuilder): List<ImplementationData>? {
    if (reader.hope(SymbolTokenType.Colon) != null) {
        return parseList(reader) { parseBase(reader, parser, builder) }
    }

    return null
}