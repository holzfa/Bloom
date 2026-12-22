package builtin.rules.expressions

import Parser
import ParserReader
import PreExpressionRule
import builtin.nodes.LiteralType
import builtin.nodes.expressions.LiteralData
import io.holzfa.bloom.lexer.builtin.tokentypes.KeywordTokenType
import io.holzfa.bloom.lexer.builtin.tokentypes.LiteralTokenType
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTreeBuilder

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