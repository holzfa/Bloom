package builtin.rules.declarations

import builtin.nodes.DeclarationView
import DeclarationRule
import Parser
import ParserReader
import builtin.helpers.*
import builtin.nodes.declarations.FunctionData
import builtin.tokentypes.KeywordTokenType
import builtin.tokentypes.SymbolTokenType
import entityTree.EntityId
import entityTree.EntityTreeBuilder

class FunctionRule(override val parser: Parser): DeclarationRule {
    override fun tryDeclaration(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos
        val mods = parseModifiers(reader)
        reader.hope(KeywordTokenType.Function) ?: return null

        val name = parseDeclarationName(reader, builder)
        val generics = parseGenericDeclaration(reader, builder)

        val parameters = parseParameterList(reader, builder)
        val returnType = if (reader.hope(SymbolTokenType.Arrow) != null) parseType(reader, builder) else null

        val body = parseBlock(reader, parser, builder)

        return builder.add(FunctionData(mods, name, generics, parameters, returnType, body, reader.range(start)))
    }
}