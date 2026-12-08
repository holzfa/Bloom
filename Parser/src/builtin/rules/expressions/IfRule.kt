package builtin.rules.expressions

import builtin.nodes.ExpressionNode
import Parser
import ParserReader
import PreExpressionRule
import builtin.helpers.parseBlock
import builtin.nodes.expressions.IfExpression
import builtin.tokentypes.KeywordTokenType
import builtin.tokentypes.SymbolTokenType
import entityTree.EntityTree

class IfRule(override val parser: Parser): PreExpressionRule {
    override fun tryExpression(reader: ParserReader, tree: EntityTree): ExpressionNode? {
        val start = reader.currentPos

        reader.hope(KeywordTokenType.If) ?: return null
        reader.hope(SymbolTokenType.ParenthesisOpen) ?: return null
        val condition = parser.requestExpression(reader)
        reader.expect(SymbolTokenType.ParenthesisClose)

        val thenBranch = parseBlock(reader, parser, tree)

        val elseBranch = if (reader.hope(KeywordTokenType.Else) != null) {
            parseBlock(reader, parser, tree)
        } else null

        return IfExpression(condition, thenBranch, elseBranch, reader.range(start), tree.uniqueId())
    }
}