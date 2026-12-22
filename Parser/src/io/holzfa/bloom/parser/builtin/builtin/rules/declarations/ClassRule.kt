package io.holzfa.bloom.parser.builtin.builtin.rules.declarations

import io.holzfa.bloom.parser.builtin.DeclarationRule
import io.holzfa.bloom.parser.builtin.Parser
import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.ClassData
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

class ClassRule(override val parser: Parser): DeclarationRule {
    override fun tryDeclaration(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos
        val mods = parseModifiers(reader)
        if (reader.hope(KeywordTokenType.Class) == null) return null

        val name = parseString(reader) ?: String.empty
        val generics = parseGenericDeclaration(reader, builder)
        val parameters = parseParameterList(reader, builder)
        val bases = parseBases(reader, parser, builder)
        val body = parseInstanceBody(reader, parser, builder)

        return builder.add(ClassData(mods, name, generics, parameters, bases, body, reader.range(start)))
    }
}