package builtin.rules.declarations

import builtin.nodes.DeclarationNode
import DeclarationRule
import Parser
import ParserReader
import builtin.helpers.parseBlock
import builtin.helpers.parseModifiers
import builtin.helpers.parseParameterList
import builtin.nodes.declarations.ConstructorDeclaration
import builtin.tokentypes.KeywordTokenType
import entityTree.EntityTree

class ConstructorRule(override val parser: Parser): DeclarationRule {
    override fun tryDeclaration(reader: ParserReader, tree: EntityTree): DeclarationNode? {
        val start = reader.currentPos
        val mods = parseModifiers(reader)

        reader.hope(KeywordTokenType.Constructor) ?: return null
        val parameters = parseParameterList(reader, tree)

        val body = parseBlock(reader, parser, tree)

        return ConstructorDeclaration(mods, parameters, body, reader.range(start), tree.uniqueId())
    }
}