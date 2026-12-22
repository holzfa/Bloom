package io.holzfa.bloom.parser.builtin.builtin.rules.declarations

import io.holzfa.bloom.parser.builtin.DeclarationRule
import io.holzfa.bloom.parser.builtin.Parser
import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.StructData
import io.holzfa.bloom.lexer.builtin.tokentypes.KeywordTokenType
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTreeBuilder
import io.holzfa.bloom.empty
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseBases
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseGenericDeclaration
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseInstanceBody
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseModifiers
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseParameterList
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseString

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