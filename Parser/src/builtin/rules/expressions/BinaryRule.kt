package builtin.rules.expressions

import builtin.nodes.ExpressionNode
import Parser
import ParserReader
import PostExpressionRule
import builtin.helpers.parseBinaryOperator
import builtin.nodes.expressions.BinaryExpression
import entityTree.EntityTree

class BinaryRule(override val parser: Parser): PostExpressionRule {
    override fun tryExpression(reader: ParserReader, expression: ExpressionNode, tree: EntityTree): ExpressionNode? {
        val start = reader.currentPos

        val op = parseBinaryOperator(reader) ?: return null
        val right = parser.requestExpression(reader)

        return BinaryExpression(expression, op, right, reader.range(start), tree.uniqueId())
    }
}