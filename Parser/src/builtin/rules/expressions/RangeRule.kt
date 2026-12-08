package builtin.rules.expressions

import builtin.nodes.ExpressionNode
import Parser
import ParserReader
import PostExpressionRule
import builtin.nodes.expressions.RangeExpression
import builtin.tokentypes.SymbolTokenType
import entityTree.EntityTree

class RangeRule(override val parser: Parser): PostExpressionRule {
    override fun tryExpression(reader: ParserReader, expression: ExpressionNode, tree: EntityTree): ExpressionNode? {
        val start = reader.currentPos

        reader.hope(SymbolTokenType.Range) ?: return null
        val to = parser.requestExpression(reader)

        return RangeExpression(expression, to, reader.range(start), tree.uniqueId())
    }
}