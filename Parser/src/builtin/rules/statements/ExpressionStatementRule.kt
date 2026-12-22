package builtin.rules.statements

import Parser
import ParserReader
import StatementRule
import builtin.nodes.statements.ExpressionStatementData
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTreeBuilder

class ExpressionStatementRule(override val parser: Parser): StatementRule {
    override fun tryStatement(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos

        val expr = parser.requestExpression(reader, builder) ?: return null

        return builder.add(ExpressionStatementData(expr, reader.range(start)))
    }
}