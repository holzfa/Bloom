package builtin.rules.expressions

import builtin.nodes.ExpressionView
import Parser
import ParserReader
import PreExpressionRule
import builtin.helpers.parseUnaryOperator
import builtin.nodes.expressions.UnaryData
import entityTree.EntityId
import entityTree.EntityTreeBuilder

class PostfixUnaryRule(override val parser: Parser): PreExpressionRule {
    override fun tryExpression(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos

        val op = parseUnaryOperator(reader) ?: return null
        val expression = parser.requestExpression(reader, builder) ?: return null

        return builder.add(UnaryData(expression, op, false, reader.range(start)))
    }
}