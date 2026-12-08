package builtin.helpers

import Parser
import ParserReader
import builtin.nodes.Block
import builtin.tokentypes.SymbolTokenType
import entityTree.EntityTree

fun parseBlock(reader: ParserReader, parser: Parser, tree: EntityTree, bracedOnly: Boolean = false, skipBlockStart: Boolean = false): Block? {
    val start = reader.currentPos

    val statements = if (reader.hope(SymbolTokenType.BraceOpen) != null) {
         parser.requestStatementsUntil(reader) { reader.hope(SymbolTokenType.BraceClose) != null }
    } else if ((skipBlockStart || reader.hope(SymbolTokenType.BlockStart) != null) && !bracedOnly) {
        listOf(parser.requestStatement(reader) ?: return null)
    } else {
        return null
    }

    return Block(statements, reader.range(start), tree.uniqueId())
}