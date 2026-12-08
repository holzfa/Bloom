package builtin.rules.statements

import Parser
import ParserReader
import builtin.nodes.StatementView
import StatementRule
import builtin.nodes.statements.ExpressionStatement
import entityTree.EntityTreeBuilder

class ExpressionStatementRule(override val parser: Parser): StatementRule {
    override fun tryStatement(reader: ParserReader, builder: EntityTreeBuilder): StatementView? {
        val start = reader.currentPos

        val expr = parser.requestExpression(reader) ?: return null

        return ExpressionStatement(expr, reader.range(start))
    }
}