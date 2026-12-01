package builtin.helpers

import ParserReader
import builtin.nodes.Identifier
import builtin.nodes.IdentifierPath
import builtin.nodes.expressions.IdentifierExpression
import builtin.tokentypes.SymbolTokenType
import builtin.tokentypes.VuraTokenType

fun parseIdentifier(reader: ParserReader): Identifier? {
    reader.save()
    val path = parsePath(reader)

    if (reader.hope(SymbolTokenType.Namespace) != null) {
        // Has namespace
        reader.commit()
        val identifier = reader.hope(VuraTokenType.Identifier)?.value ?: return null

        return Identifier(path, identifier)
    } else {
        // Does not have namespace
        reader.rollBack()
        val identifier = reader.hope(VuraTokenType.Identifier)?.value ?: return null

        return Identifier(null, identifier)
    }
}

fun parsePath(reader: ParserReader): IdentifierPath? {
    return IdentifierPath(
        parseList(reader, SymbolTokenType.Dot) {
            reader.hope(VuraTokenType.Identifier)?.value
        } ?: return null
    )
}