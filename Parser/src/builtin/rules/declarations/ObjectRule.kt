package builtin.rules.declarations

import DeclarationNode
import DeclarationRule
import Parser
import ParserReader
import builtin.helpers.parseBases
import builtin.helpers.parseIdentifier
import builtin.helpers.parseInstanceBody
import builtin.helpers.parseModifiers
import builtin.helpers.parseString
import builtin.nodes.Identifier
import builtin.nodes.declarations.ObjectDeclaration
import builtin.tokentypes.KeywordTokenType
import empty

class ObjectRule(override val parser: Parser): DeclarationRule {
    override fun tryDeclaration(reader: ParserReader): DeclarationNode? {
        val start = reader.currentPos
        val mods = parseModifiers(reader)
        if (reader.hope(KeywordTokenType.Object) == null) return null

        val name = parseString(reader) ?: String.empty
        val bases = parseBases(reader, parser)
        val body = parseInstanceBody(reader, parser)

        return ObjectDeclaration(mods, name, bases, body, reader.range(start))
    }
}