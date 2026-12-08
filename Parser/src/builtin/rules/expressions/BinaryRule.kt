package builtin.rules.expressions

import builtin.nodes.ExpressionView
import Parser
import ParserReader
import PostExpressionRule
import builtin.helpers.parseBinaryOperator
import builtin.nodes.expressions.BinaryExpression
import entityTree.EntityTreeBuilder

class BinaryRule(override val parser: Parser): PostExpressionRule {
    override fun tryExpression(reader: ParserReader, expression: ExpressionView, builder: EntityTreeBuilder): ExpressionView? {
        val start = reader.currentPos

        val op = parseBinaryOperator(reader) ?: return null
        val right = parser.requestExpression(reader)

        return BinaryExpression(expression, op, right, reader.range(start))
    }
}