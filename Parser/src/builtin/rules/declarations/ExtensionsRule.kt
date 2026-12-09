package builtin.rules.declarations

import builtin.nodes.DeclarationView
import DeclarationRule
import builtin.nodes.ErrorTypeData
import Parser
import ParserReader
import builtin.helpers.parseInstanceBody
import builtin.helpers.parseType
import builtin.nodes.declarations.ExtensionsData
import builtin.tokentypes.KeywordTokenType
import entityTree.EntityTreeBuilder

class ExtensionsRule(override val parser: Parser): DeclarationRule {
    override fun tryDeclaration(reader: ParserReader, builder: EntityTreeBuilder): DeclarationView? {
        val start = reader.currentPos
        if (reader.hope(KeywordTokenType.Extensions) == null) return null

        val type = parseType(reader, builder) ?: ErrorTypeData(reader.range(start))
        val body = parseInstanceBody(reader, parser)

        return ExtensionsData(type, body, reader.range(start))
    }
}