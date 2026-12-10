package builtin.helpers

import Parser
import ParserReader
import builtin.nodes.MatchMemberData
import builtin.tokentypes.SymbolTokenType
import entityTree.EntityId
import entityTree.EntityTreeBuilder

fun parseMatchMember(reader: ParserReader, parser: Parser, builder: EntityTreeBuilder): EntityId? {
    val start = reader.currentPos

    val pattern = parser.requestExpression(reader, builder) ?: return null
    reader.expect(SymbolTokenType.BlockStart)
    val body = if (reader.isNext(SymbolTokenType.BraceOpen)) parseBlock(reader, parser, builder, bracedOnly = true)
        else parseBlock(reader, parser, builder, skipBlockStart = true)

    return builder.add(MatchMemberData(pattern, body, reader.range(start)))
}