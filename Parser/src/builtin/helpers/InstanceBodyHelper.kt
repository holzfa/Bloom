package builtin.helpers

import builtin.nodes.DeclarationNode
import Parser
import ParserReader
import builtin.tokentypes.SymbolTokenType

fun parseInstanceBody(reader: ParserReader, parser: Parser): List<DeclarationNode>? {
    return if (reader.hope(SymbolTokenType.BraceOpen) != null) {
        parser.requestDeclarationsUntil(reader) { reader.hope(SymbolTokenType.BraceClose) != null }
    } else {
        null
    }
}