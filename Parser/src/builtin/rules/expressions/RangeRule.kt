package builtin.rules.expressions

import builtin.nodes.ExpressionView
import Parser
import ParserReader
import PostExpressionRule
import builtin.nodes.expressions.RangeExpression
import builtin.tokentypes.SymbolTokenType
import entityTree.EntityTreeBuilder

class RangeRule(override val parser: Parser): PostExpressionRule {
    override fun tryExpression(reader: ParserReader, expression: ExpressionView, builder: EntityTreeBuilder): ExpressionView? {
        val start = reader.currentPos

        reader.hope(SymbolTokenType.Range) ?: return null
        val to = parser.requestExpression(reader)

        return RangeExpression(expression, to, reader.range(start))
    }
}