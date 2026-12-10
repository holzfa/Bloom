package builtin.rules.declarations

import builtin.nodes.DeclarationView
import DeclarationRule
import Parser
import ParserReader
import builtin.helpers.*
import builtin.nodes.declarations.StructData
import builtin.tokentypes.KeywordTokenType
import empty
import entityTree.EntityId
import entityTree.EntityTreeBuilder

class StructRule(override val parser: Parser): DeclarationRule {
    override fun tryDeclaration(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos
        val mods = parseModifiers(reader)
        if (reader.hope(KeywordTokenType.Struct) == null) return null

        val name = parseString(reader) ?: String.empty
        val generics = parseGenericDeclaration(reader, builder)
        val parameters = parseParameterList(reader, builder)
        val bases = parseBases(reader, parser, builder)
        val body = parseInstanceBody(reader, parser, builder)

        return builder.add(StructData(mods, name, generics, parameters, bases, body, reader.range(start)))
    }
}