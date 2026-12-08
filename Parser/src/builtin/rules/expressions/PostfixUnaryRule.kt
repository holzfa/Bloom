package builtin.rules.expressions

import builtin.nodes.ExpressionNode
import Parser
import ParserReader
import PreExpressionRule
import builtin.helpers.parseUnaryOperator
import builtin.nodes.expressions.UnaryExpression
import entityTree.EntityTree

class PostfixUnaryRule(override val parser: Parser): PreExpressionRule {
    override fun tryExpression(reader: ParserReader, tree: EntityTree): ExpressionNode? {
        val start = reader.currentPos

        val op = parseUnaryOperator(reader) ?: return null
        val expression = parser.requestExpression(reader) ?: return null

        return UnaryExpression(expression, op, false, reader.range(start), tree.uniqueId())
    }
}