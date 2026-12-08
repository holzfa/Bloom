package builtin.rules.expressions

import builtin.nodes.ExpressionView
import Parser
import ParserReader
import PreExpressionRule
import builtin.tokentypes.SymbolTokenType
import entityTree.EntityTreeBuilder

class BoxedRule(override val parser: Parser): PreExpressionRule {
    override fun tryExpression(reader: ParserReader, builder: EntityTreeBuilder): ExpressionView? {
        reader.hope(SymbolTokenType.ParenthesisOpen) ?: return null
        val expr = parser.requestExpression(reader)
        reader.expect(SymbolTokenType.ParenthesisClose)

        return expr
    }
}