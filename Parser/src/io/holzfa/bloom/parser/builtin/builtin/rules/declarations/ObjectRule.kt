package io.holzfa.bloom.parser.builtin.builtin.rules.declarations

import io.holzfa.bloom.parser.builtin.DeclarationRule
import io.holzfa.bloom.parser.builtin.Parser
import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseBases
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseInstanceBody
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseModifiers
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseString
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.ObjectData
import io.holzfa.bloom.lexer.builtin.tokentypes.KeywordTokenType
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTreeBuilder
import io.holzfa.bloom.empty

class ObjectRule(override val parser: Parser): DeclarationRule {
    override fun tryDeclaration(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos
        val mods = parseModifiers(reader)
        if (reader.hope(KeywordTokenType.Object) == null) return null

        val name = parseString(reader) ?: String.empty
        val bases = parseBases(reader, parser, builder)
        val body = parseInstanceBody(reader, parser, builder)

        return builder.add(ObjectData(mods, name, bases, body, reader.range(start)))
    }
}