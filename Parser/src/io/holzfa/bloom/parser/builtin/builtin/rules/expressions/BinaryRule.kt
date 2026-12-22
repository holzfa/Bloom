package io.holzfa.bloom.parser.builtin.builtin.rules.expressions

import io.holzfa.bloom.parser.builtin.Parser
import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.parser.builtin.PostExpressionRule
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseBinaryOperator
import io.holzfa.bloom.parser.builtin.builtin.nodes.expressions.BinaryData
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTreeBuilder

class BinaryRule(override val parser: Parser): PostExpressionRule {
    override fun tryExpression(reader: ParserReader, expression: EntityId, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos

        val op = parseBinaryOperator(reader) ?: return null
        val right = parser.requestExpression(reader, builder)

        return builder.add(BinaryData(expression, op, right, reader.range(start)))
    }
}