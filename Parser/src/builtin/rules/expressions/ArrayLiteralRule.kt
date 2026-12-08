package builtin.rules.expressions

import builtin.nodes.ExpressionNode
import Parser
import ParserReader
import PreExpressionRule
import builtin.helpers.hasNewlineBefore
import builtin.helpers.parseExpressionList
import builtin.nodes.expressions.ArrayLiteralExpression
import builtin.tokentypes.SymbolTokenType
import entityTree.EntityTree

class ArrayLiteralRule(override val parser: Parser): PreExpressionRule {
    override fun tryExpression(reader: ParserReader, tree: EntityTree): ExpressionNode? {
        val start = reader.currentPos
        if (reader.hasNewlineBefore()) return null

        val elements = parseExpressionList(SymbolTokenType.SquareOpen, SymbolTokenType.SquareClose, reader, parser) ?: return null

        return ArrayLiteralExpression(elements, reader.range(start), tree.uniqueId())
    }
}