package io.holzfa.bloom.parser.builtin.builtin.helpers

import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.parser.builtin.builtin.nodes.Identifier
import io.holzfa.bloom.parser.builtin.builtin.nodes.IdentifierPath
import io.holzfa.bloom.lexer.builtin.tokentypes.SymbolTokenType
import io.holzfa.bloom.lexer.builtin.tokentypes.VuraTokenType

fun parseString(reader: ParserReader): String? = reader.hope(VuraTokenType.Identifier)?.value

fun parseIdentifier(reader: ParserReader): Identifier? {
    reader.save()
    val path = parsePath(reader)

    if (reader.hope(SymbolTokenType.Namespace) != null) {
        // Has namespace
        reader.commit()
        val identifier = parseString(reader) ?: return null

        return Identifier(path, identifier)
    } else {
        // Does not have namespace
        reader.rollBack()
        val identifier = parseString(reader) ?: return null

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