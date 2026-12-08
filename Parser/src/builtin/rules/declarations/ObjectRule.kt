package builtin.rules.declarations

import builtin.nodes.DeclarationView
import DeclarationRule
import Parser
import ParserReader
import builtin.helpers.parseBases
import builtin.helpers.parseInstanceBody
import builtin.helpers.parseModifiers
import builtin.helpers.parseString
import builtin.nodes.declarations.ObjectData
import builtin.tokentypes.KeywordTokenType
import empty
import entityTree.EntityTreeBuilder

class ObjectRule(override val parser: Parser): DeclarationRule {
    override fun tryDeclaration(reader: ParserReader, builder: EntityTreeBuilder): DeclarationView? {
        val start = reader.currentPos
        val mods = parseModifiers(reader)
        if (reader.hope(KeywordTokenType.Object) == null) return null

        val name = parseString(reader) ?: String.empty
        val bases = parseBases(reader, parser, builder)
        val body = parseInstanceBody(reader, parser)

        return ObjectData(mods, name, bases, body, reader.range(start))
    }
}