package io.holzfa.bloom.parser.builtin.builtin.rules.expressions

import io.holzfa.bloom.parser.builtin.Parser
import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.parser.builtin.PreExpressionRule
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseUnaryOperator
import io.holzfa.bloom.parser.builtin.builtin.nodes.expressions.UnaryData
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