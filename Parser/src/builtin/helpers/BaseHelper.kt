package builtin.helpers

import builtin.nodes.ExpressionNode
import Parser
import ParserReader
import builtin.nodes.ImplementationNode
import builtin.tokentypes.SymbolTokenType
import entityTree.EntityTree

fun parseBase(reader: ParserReader, parser: Parser, tree: EntityTree): ImplementationNode? {
    val start = reader.currentPos

    val type = parseType(reader, tree) ?: return null
    if (reader.hope(SymbolTokenType.ParenthesisOpen) != null) {
        val params = mutableListOf<ExpressionNode>()
        while (!reader.isAtEnd && reader.hope(SymbolTokenType.ParenthesisClose) == null) {
            val param = parser.requestExpression(reader)
            if (param != null) params.add(param)
        }
        return ImplementationNode(type, params, reader.range(start), tree.uniqueId())
    } else {
        return ImplementationNode(type, null, reader.range(start), tree.uniqueId())
    }
}

fun parseBases(reader: ParserReader, parser: Parser, tree: EntityTree): List<ImplementationNode>? {
    if (reader.hope(SymbolTokenType.Colon) != null) {
        return parseList(reader) { parseBase(reader, parser, tree) }
    }

    return null
}