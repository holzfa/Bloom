package builtin.helpers

import Parser
import ParserReader
import builtin.nodes.expressions.MatchMember
import builtin.tokentypes.SymbolTokenType
import entityTree.EntityTree

fun parseMatchMember(reader: ParserReader, parser: Parser, tree: EntityTree): MatchMember? {
    val start = reader.currentPos

    val pattern = parser.requestExpression(reader) ?: return null
    reader.expect(SymbolTokenType.BlockStart)
    val body = if (reader.isNext(SymbolTokenType.BraceOpen)) parseBlock(reader, parser, tree, bracedOnly = true)
        else parseBlock(reader, parser, tree, skipBlockStart = true)

    return MatchMember(pattern, body, reader.range(start), tree.uniqueId())
}