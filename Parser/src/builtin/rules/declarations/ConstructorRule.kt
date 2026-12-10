package builtin.rules.declarations

import builtin.nodes.DeclarationView
import DeclarationRule
import Parser
import ParserReader
import builtin.helpers.parseBlock
import builtin.helpers.parseModifiers
import builtin.helpers.parseParameterList
import builtin.nodes.declarations.ConstructorData
import builtin.tokentypes.KeywordTokenType
import entityTree.EntityId
import entityTree.EntityTreeBuilder

class ConstructorRule(override val parser: Parser): DeclarationRule {
    override fun tryDeclaration(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos
        val mods = parseModifiers(reader)

        reader.hope(KeywordTokenType.Constructor) ?: return null
        val parameters = parseParameterList(reader, builder)

        val body = parseBlock(reader, parser, builder)

        return builder.add(ConstructorData(mods, parameters, body, reader.range(start)))
    }
}