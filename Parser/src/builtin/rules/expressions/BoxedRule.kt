package builtin.rules.expressions

import builtin.nodes.ExpressionNode
import Parser
import ParserReader
import PreExpressionRule
import builtin.tokentypes.SymbolTokenType
import entityTree.EntityTree

class BoxedRule(override val parser: Parser): PreExpressionRule {
    override fun tryExpression(reader: ParserReader, tree: EntityTree): ExpressionNode? {
        reader.hope(SymbolTokenType.ParenthesisOpen) ?: return null
        val expr = parser.requestExpression(reader)
        reader.expect(SymbolTokenType.ParenthesisClose)

        return expr
    }
}