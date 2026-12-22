package io.holzfa.bloom.parser.builtin.builtin.rules.expressions

import io.holzfa.bloom.parser.builtin.Parser
import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.parser.builtin.PostExpressionRule
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseUnaryOperator
import io.holzfa.bloom.parser.builtin.builtin.nodes.expressions.UnaryData
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTreeBuilder

class UnaryRule(override val parser: Parser): PostExpressionRule {
    override fun tryExpression(reader: ParserReader, expression: EntityId, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos

        val op = parseUnaryOperator(reader) ?: return null

        return builder.add(UnaryData(expression, op, true, reader.range(start)))
    }
}