package builtin.rules.expressions

import builtin.nodes.ExpressionView
import Parser
import ParserReader
import PreExpressionRule
import builtin.helpers.parseBlock
import builtin.nodes.expressions.IfExpression
import builtin.tokentypes.KeywordTokenType
import builtin.tokentypes.SymbolTokenType
import entityTree.EntityTreeBuilder

class IfRule(override val parser: Parser): PreExpressionRule {
    override fun tryExpression(reader: ParserReader, builder: EntityTreeBuilder): ExpressionView? {
        val start = reader.currentPos

        reader.hope(KeywordTokenType.If) ?: return null
        reader.hope(SymbolTokenType.ParenthesisOpen) ?: return null
        val condition = parser.requestExpression(reader)
        reader.expect(SymbolTokenType.ParenthesisClose)

        val thenBranch = parseBlock(reader, parser, builder)

        val elseBranch = if (reader.hope(KeywordTokenType.Else) != null) {
            parseBlock(reader, parser, builder)
        } else null

        return IfExpression(condition, thenBranch, elseBranch, reader.range(start))
    }
}