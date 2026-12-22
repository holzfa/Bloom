package builtin.rules.expressions

import Parser
import ParserReader
import PreExpressionRule
import builtin.helpers.parseUnaryOperator
import builtin.nodes.expressions.UnaryData
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTreeBuilder

class PostfixUnaryRule(override val parser: Parser): PreExpressionRule {
    override fun tryExpression(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos

        val op = parseUnaryOperator(reader) ?: return null
        val expression = parser.requestExpression(reader, builder) ?: return null

        return builder.add(UnaryData(expression, op, false, reader.range(start)))
    }
}