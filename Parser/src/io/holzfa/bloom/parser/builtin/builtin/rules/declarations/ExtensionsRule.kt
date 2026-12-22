package io.holzfa.bloom.parser.builtin.builtin.rules.declarations

import io.holzfa.bloom.parser.builtin.DeclarationRule
import io.holzfa.bloom.parser.builtin.ErrorTypeData
import io.holzfa.bloom.parser.builtin.Parser
import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseInstanceBody
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseType
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.ExtensionsData
import io.holzfa.bloom.lexer.builtin.tokentypes.KeywordTokenType
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTreeBuilder

class ExtensionsRule(override val parser: Parser): DeclarationRule {
    override fun tryDeclaration(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos
        if (reader.hope(KeywordTokenType.Extensions) == null) return null

        val type = parseType(reader, builder) ?: builder.add(ErrorTypeData(reader.range(start)))
        val body = parseInstanceBody(reader, parser, builder)

        return builder.add(ExtensionsData(type, body, reader.range(start)))
    }
}