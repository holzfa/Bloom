package builtin.rules.expressions

import builtin.nodes.ExpressionView
import Parser
import ParserReader
import PreExpressionRule
import builtin.nodes.LiteralType
import builtin.nodes.expressions.LiteralData
import builtin.tokentypes.KeywordTokenType
import builtin.tokentypes.LiteralTokenType
import entityTree.EntityId
import entityTree.EntityTreeBuilder

private val keywordTypes = hashSetOf(
    KeywordTokenType.It,
    KeywordTokenType.Self,
    KeywordTokenType.Null,
    KeywordTokenType.True,
    KeywordTokenType.False
)

class LiteralRule(override val parser: Parser): PreExpressionRule {
    override fun tryExpression(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos

        val literal = reader.advance()
        val lit = if (literal.type is LiteralTokenType) {
            LiteralType.fromLiteral(literal.type as LiteralTokenType)
        } else if (keywordTypes.contains(literal.type)) {
            LiteralType.fromKeyword(literal.type as KeywordTokenType)!!
        } else null

        return if (lit != null) builder.add(LiteralData(lit, literal.value, reader.range(start)))
        else null
    }
}