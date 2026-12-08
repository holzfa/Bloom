package builtin.rules.declarations

import builtin.nodes.DeclarationNode
import DeclarationRule
import Parser
import ParserReader
import builtin.helpers.*
import builtin.nodes.declarations.ClassDeclaration
import builtin.tokentypes.KeywordTokenType
import empty
import entityTree.EntityTree

class ClassRule(override val parser: Parser): DeclarationRule {
    override fun tryDeclaration(reader: ParserReader, tree: EntityTree): DeclarationNode? {
        val start = reader.currentPos
        val mods = parseModifiers(reader)
        if (reader.hope(KeywordTokenType.Class) == null) return null

        val name = parseString(reader) ?: String.empty
        val generics = parseGenericDeclaration(reader, tree)
        val parameters = parseParameterList(reader, tree)
        val bases = parseBases(reader, parser, tree)
        val body = parseInstanceBody(reader, parser)

        return ClassDeclaration(mods, name, generics, parameters, bases, body, reader.range(start), tree.uniqueId())
    }
}