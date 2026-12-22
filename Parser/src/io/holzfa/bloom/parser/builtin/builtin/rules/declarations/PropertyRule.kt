package io.holzfa.bloom.parser.builtin.builtin.rules.declarations

import io.holzfa.bloom.parser.builtin.DeclarationRule
import io.holzfa.bloom.parser.builtin.Parser
import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.lexer.TokenType
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseBlock
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseDeclarationName
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseModifiers
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseType
import io.holzfa.bloom.parser.builtin.builtin.nodes.PropertyAccessorData
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.PropertyData
import io.holzfa.bloom.lexer.builtin.tokentypes.KeywordTokenType
import io.holzfa.bloom.lexer.builtin.tokentypes.SymbolTokenType
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTreeBuilder

class PropertyRule(override val parser: Parser): DeclarationRule {
    override fun tryDeclaration(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos
        val mods = parseModifiers(reader)
        reader.hope(KeywordTokenType.Property) ?: return null

        val name = parseDeclarationName(reader, builder)
        val type = if (reader.hope(SymbolTokenType.Colon) != null) parseType(reader, builder) else null

        val accessors = parseAccessors(reader, builder)
        val init = if (reader.hope(SymbolTokenType.Assign) != null) parser.requestExpression(reader, builder) else null

        return builder.add(PropertyData(mods, name, type, accessors.first, accessors.second, init, reader.range(start)))
    }

    private fun parseAccessors(reader: ParserReader, builder: EntityTreeBuilder): Pair<EntityId?, EntityId?> {
        if (reader.hope(SymbolTokenType.BraceOpen) != null) {
            val getAccessor: (TokenType) -> EntityId? = {
                val accessorStart = reader.currentPos

                if (reader.hope(it) != null) {
                    val body = parseBlock(reader, parser, builder)

                    builder.add(PropertyAccessorData(body, reader.range(accessorStart)))
                } else null
            }

            val getter = getAccessor(KeywordTokenType.Get)
            val setter = getAccessor(KeywordTokenType.Set)

            reader.expect(SymbolTokenType.BraceClose)

            return Pair(getter, setter)
        } else {
            return Pair(null, null)
        }
    }
}