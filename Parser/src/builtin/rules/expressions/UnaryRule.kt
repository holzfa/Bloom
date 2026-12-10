package builtin.rules.expressions

import builtin.nodes.ExpressionView
import Parser
import ParserReader
import PostExpressionRule
import builtin.helpers.parseUnaryOperator
import builtin.nodes.expressions.UnaryData
import entityTree.EntityId
import entityTree.EntityTreeBuilder

class UnaryRule(override val parser: Parser): PostExpressionRule {
    override fun tryExpression(reader: ParserReader, expression: EntityId, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos

        val op = parseUnaryOperator(reader) ?: return null

        return builder.add(UnaryData(expression, op, true, reader.range(start)))
    }
}