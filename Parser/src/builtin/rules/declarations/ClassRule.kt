package builtin.rules.declarations

import DeclarationNode
import DeclarationRule
import Parser
import ParserReader
import builtin.helpers.*
import builtin.nodes.Identifier
import builtin.nodes.declarations.ClassDeclaration
import builtin.tokentypes.KeywordTokenType
import empty

class ClassRule(override val parser: Parser): DeclarationRule {
    override fun tryDeclaration(reader: ParserReader): DeclarationNode? {
        val start = reader.currentPos
        val mods = parseModifiers(reader)
        if (reader.hope(KeywordTokenType.Class) == null) return null

        val name = parseString(reader) ?: String.empty
        val generics = parseGenericDeclaration(reader)
        val parameters = parseParameterList(reader)
        val bases = parseBases(reader, parser)
        val body = parseInstanceBody(reader, parser)

        return ClassDeclaration(mods, name, generics, parameters, bases, body, reader.range(start))
    }
}