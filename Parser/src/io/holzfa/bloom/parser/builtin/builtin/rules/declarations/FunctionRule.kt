package io.holzfa.bloom.parser.builtin.builtin.rules.declarations

import io.holzfa.bloom.parser.builtin.DeclarationRule
import io.holzfa.bloom.parser.builtin.Parser
import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.FunctionData
import io.holzfa.bloom.lexer.builtin.tokentypes.KeywordTokenType
import io.holzfa.bloom.lexer.builtin.tokentypes.SymbolTokenType
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTreeBuilder
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseBlock
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseDeclarationName
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseGenericDeclaration
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseModifiers
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseParameterList
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseType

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