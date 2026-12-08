package builtin.rules.expressions

import builtin.nodes.ExpressionNode
import Parser
import ParserReader
import PostExpressionRule
import builtin.helpers.hasNewlineBefore
import builtin.nodes.expressions.IndexExpression
import builtin.tokentypes.SymbolTokenType
import entityTree.EntityTree

class IndexRule(override val parser: Parser): PostExpressionRule {
    override fun tryExpression(reader: ParserReader, expression: ExpressionNode, tree: EntityTree): ExpressionNode? {
        val start = reader.currentPos
        if (reader.hasNewlineBefore()) return null

        reader.hope(SymbolTokenType.SquareOpen) ?: return null
        val index = parser.requestExpression(reader) ?: return null
        reader.expect(SymbolTokenType.SquareClose)

        return IndexExpression(expression, index, reader.range(start), tree.uniqueId())
    }
}