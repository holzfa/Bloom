package io.holzfa.bloom.parser.builtin.builtin.rules.expressions

import io.holzfa.bloom.parser.builtin.Parser
import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.parser.builtin.PostExpressionRule
import io.holzfa.bloom.parser.builtin.builtin.helpers.hasNewlineBefore
import io.holzfa.bloom.parser.builtin.builtin.nodes.expressions.IndexData
import io.holzfa.bloom.lexer.builtin.tokentypes.SymbolTokenType
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTreeBuilder

class IndexRule(override val parser: Parser): PostExpressionRule {
    override fun tryExpression(reader: ParserReader, expression: EntityId, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos
        if (reader.hasNewlineBefore()) return null

        reader.hope(SymbolTokenType.SquareOpen) ?: return null
        val index = parser.requestExpression(reader, builder) ?: return null
        reader.expect(SymbolTokenType.SquareClose)

        return builder.add(IndexData(expression, index, reader.range(start)))
    }
}