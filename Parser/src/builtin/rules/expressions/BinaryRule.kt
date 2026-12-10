package builtin.rules.expressions

import builtin.nodes.ExpressionView
import Parser
import ParserReader
import PostExpressionRule
import builtin.helpers.parseBinaryOperator
import builtin.nodes.expressions.BinaryData
import entityTree.EntityId
import entityTree.EntityTreeBuilder

class BinaryRule(override val parser: Parser): PostExpressionRule {
    override fun tryExpression(reader: ParserReader, expression: EntityId, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos

        val op = parseBinaryOperator(reader) ?: return null
        val right = parser.requestExpression(reader, builder)

        return builder.add(BinaryData(expression, op, right, reader.range(start)))
    }
}