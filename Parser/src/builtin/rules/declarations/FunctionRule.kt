package builtin.rules.declarations

import DeclarationRule
import Parser
import ParserReader
import builtin.helpers.*
import builtin.nodes.declarations.FunctionData
import io.holzfa.bloom.lexer.builtin.tokentypes.KeywordTokenType
import io.holzfa.bloom.lexer.builtin.tokentypes.SymbolTokenType
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTreeBuilder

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