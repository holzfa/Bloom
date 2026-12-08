package builtin.rules.declarations

import builtin.nodes.DeclarationNode
import DeclarationRule
import Parser
import ParserReader
import builtin.helpers.parseBases
import builtin.helpers.parseInstanceBody
import builtin.helpers.parseModifiers
import builtin.helpers.parseString
import builtin.nodes.declarations.ObjectDeclaration
import builtin.tokentypes.KeywordTokenType
import empty
import entityTree.EntityTree

class ObjectRule(override val parser: Parser): DeclarationRule {
    override fun tryDeclaration(reader: ParserReader, tree: EntityTree): DeclarationNode? {
        val start = reader.currentPos
        val mods = parseModifiers(reader)
        if (reader.hope(KeywordTokenType.Object) == null) return null

        val name = parseString(reader) ?: String.empty
        val bases = parseBases(reader, parser, tree)
        val body = parseInstanceBody(reader, parser)

        return ObjectDeclaration(mods, name, bases, body, reader.range(start), tree.uniqueId())
    }
}