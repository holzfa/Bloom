package builtin.rules.declarations

import builtin.nodes.DeclarationNode
import DeclarationRule
import builtin.nodes.ErrorType
import Parser
import ParserReader
import builtin.helpers.parseInstanceBody
import builtin.helpers.parseType
import builtin.nodes.declarations.ExtensionsDeclaration
import builtin.tokentypes.KeywordTokenType
import entityTree.EntityTree

class ExtensionsRule(override val parser: Parser): DeclarationRule {
    override fun tryDeclaration(reader: ParserReader, tree: EntityTree): DeclarationNode? {
        val start = reader.currentPos
        if (reader.hope(KeywordTokenType.Extensions) == null) return null

        val type = parseType(reader, tree) ?: ErrorType(reader.range(start), tree.uniqueId())
        val body = parseInstanceBody(reader, parser)

        return ExtensionsDeclaration(type, body, reader.range(start), tree.uniqueId())
    }
}