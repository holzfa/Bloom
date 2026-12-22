package builtin.rules.expressions

import Parser
import ParserReader
import PreExpressionRule
import builtin.helpers.hasNewlineBefore
import builtin.helpers.parseExpressionList
import builtin.nodes.expressions.ArrayLiteralData
import io.holzfa.bloom.lexer.builtin.tokentypes.SymbolTokenType
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTreeBuilder

class ArrayLiteralRule(override val parser: Parser): PreExpressionRule {
    override fun tryExpression(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos
        if (reader.hasNewlineBefore()) return null

        val elements = parseExpressionList(SymbolTokenType.SquareOpen, SymbolTokenType.SquareClose, reader, parser, builder) ?: return null

        return builder.add(ArrayLiteralData(elements, reader.range(start)))
    }
}