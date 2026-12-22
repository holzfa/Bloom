package io.holzfa.bloom.parser.builtin.builtin.rules.declarations

import io.holzfa.bloom.parser.builtin.DeclarationRule
import io.holzfa.bloom.parser.builtin.Parser
import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseModifiers
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseString
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseType
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseVariableMod
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.VariableDeclarationData
import io.holzfa.bloom.lexer.builtin.tokentypes.SymbolTokenType
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTreeBuilder
import io.holzfa.bloom.empty

class VariableDeclarationRule(override val parser: Parser): DeclarationRule {
    override fun tryDeclaration(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos
        val mods = parseModifiers(reader)
        val kind = parseVariableMod(reader) ?: return null

        val name = parseString(reader) ?: String.empty
        val type = if (reader.hope(SymbolTokenType.Colon) != null) parseType(reader, builder) else null
        val init = if (reader.hope(SymbolTokenType.Assign) != null) parser.requestExpression(reader, builder) else null

        return builder.add(VariableDeclarationData(mods, kind, name, type, init, reader.range(start)))
    }
}