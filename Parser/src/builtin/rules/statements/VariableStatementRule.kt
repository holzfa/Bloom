package builtin.rules.statements

import Parser
import ParserReader
import StatementRule
import builtin.helpers.parseIdentifier
import builtin.helpers.parseType
import builtin.helpers.parseVariableMod
import builtin.nodes.Identifier
import builtin.nodes.statements.VariableStatementData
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