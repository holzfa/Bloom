package io.holzfa.bloom.parser.builtin.builtin.rules.expressions

import io.holzfa.bloom.parser.builtin.Parser
import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.parser.builtin.PreExpressionRule
import io.holzfa.bloom.parser.builtin.builtin.helpers.hasNewlineBefore
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseExpressionList
import io.holzfa.bloom.parser.builtin.builtin.nodes.expressions.ArrayLiteralData
import io.holzfa.bloom.lexer.builtin.tokentypes.SymbolTokenType
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTreeBuilder

class ArrayLiteralRule(override val parser: Parser): PreExpressionRule {
    override fun tryExpression(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos
        if (reader.hasNewlineBefore()) return null

        val elements = parseExpressionList(
            SymbolTokenType.SquareOpen,
            SymbolTokenType.SquareClose,
            reader,
            parser,
            builder
        ) ?: return null

        return builder.add(ArrayLiteralData(elements, reader.range(start)))
    }
}