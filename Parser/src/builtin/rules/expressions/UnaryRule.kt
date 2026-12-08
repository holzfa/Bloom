package builtin.rules.expressions

import builtin.nodes.ExpressionView
import Parser
import ParserReader
import PostExpressionRule
import builtin.helpers.parseUnaryOperator
import builtin.nodes.expressions.UnaryExpression
import entityTree.EntityTreeBuilder

class UnaryRule(override val parser: Parser): PostExpressionRule {
    override fun tryExpression(reader: ParserReader, expression: ExpressionView, builder: EntityTreeBuilder): ExpressionView? {
        val start = reader.currentPos

        val op = parseUnaryOperator(reader) ?: return null

        return UnaryExpression(expression, op, true, reader.range(start))
    }
}