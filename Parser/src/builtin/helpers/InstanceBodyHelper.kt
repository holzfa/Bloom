package builtin.helpers

import Parser
import ParserReader
import builtin.tokentypes.SymbolTokenType
import entityTree.EntityList
import entityTree.EntityTreeBuilder

fun parseInstanceBody(reader: ParserReader, parser: Parser, builder: EntityTreeBuilder): EntityList? {
    return if (reader.hope(SymbolTokenType.BraceOpen) != null) {
        parser.requestDeclarationsUntil(reader, builder) { reader.hope(SymbolTokenType.BraceClose) != null }
    } else {
        null
    }
}