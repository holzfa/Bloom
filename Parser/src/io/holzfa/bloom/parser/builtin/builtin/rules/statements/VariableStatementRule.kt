package io.holzfa.bloom.parser.builtin.builtin.rules.statements

import io.holzfa.bloom.parser.builtin.Parser
import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.parser.builtin.StatementRule
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseIdentifier
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseType
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseVariableMod
import io.holzfa.bloom.parser.builtin.builtin.nodes.Identifier
import io.holzfa.bloom.parser.builtin.builtin.nodes.statements.VariableStatementData
import io.holzfa.bloom.lexer.builtin.tokentypes.SymbolTokenType
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTreeBuilder

class VariableStatementRule(override val parser: Parser): StatementRule {
    override fun tryStatement(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos
        val kind = parseVariableMod(reader) ?: return null

        val name = parseIdentifier(reader) ?: Identifier.empty
        val type = if (reader.hope(SymbolTokenType.Colon) != null) parseType(reader, builder) else null
        val init = if (reader.hope(SymbolTokenType.Assign) != null) parser.requestExpression(reader, builder) else null

        return builder.add(VariableStatementData(kind, name, type, init, reader.range(start)))
    }
}