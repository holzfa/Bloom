package builtin.rules.expressions

import builtin.nodes.ExpressionView
import Parser
import ParserReader
import PreExpressionRule
import builtin.helpers.hasNewlineBefore
import builtin.helpers.parseExpressionList
import builtin.nodes.expressions.ArrayLiteralData
import builtin.tokentypes.SymbolTokenType
import entityTree.EntityTreeBuilder

class ArrayLiteralRule(override val parser: Parser): PreExpressionRule {
    override fun tryExpression(reader: ParserReader, builder: EntityTreeBuilder): ExpressionView? {
        val start = reader.currentPos
        if (reader.hasNewlineBefore()) return null

        val elements = parseExpressionList(SymbolTokenType.SquareOpen, SymbolTokenType.SquareClose, reader, parser) ?: return null

        return ArrayLiteralData(elements, reader.range(start))
    }
}