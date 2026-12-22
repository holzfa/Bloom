package builtin.rules.declarations

import DeclarationRule
import ErrorTypeData
import Parser
import ParserReader
import builtin.helpers.parseInstanceBody
import builtin.helpers.parseType
import builtin.nodes.declarations.ExtensionsData
import io.holzfa.bloom.lexer.builtin.tokentypes.KeywordTokenType
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTreeBuilder

class ExtensionsRule(override val parser: Parser): DeclarationRule {
    override fun tryDeclaration(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos
        if (reader.hope(KeywordTokenType.Extensions) == null) return null

        val type = parseType(reader, builder) ?: builder.add(ErrorTypeData(reader.range(start)))
        val body = parseInstanceBody(reader, parser, builder)

        return builder.add(ExtensionsData(type, body, reader.range(start)))
    }
}