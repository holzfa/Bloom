package io.holzfa.bloom.parser.builtin.builtin.rules.expressions

import io.holzfa.bloom.parser.builtin.Parser
import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.parser.builtin.PreExpressionRule
import io.holzfa.bloom.parser.builtin.builtin.nodes.LiteralType
import io.holzfa.bloom.parser.builtin.builtin.nodes.expressions.LiteralData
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