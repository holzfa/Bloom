package io.holzfa.bloom.parser.builtin.builtin.rules.expressions

import io.holzfa.bloom.parser.builtin.Parser
import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.parser.builtin.PreExpressionRule
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseBlock
import io.holzfa.bloom.parser.builtin.builtin.nodes.expressions.IfData
import io.holzfa.bloom.lexer.builtin.tokentypes.KeywordTokenType
import io.holzfa.bloom.lexer.builtin.tokentypes.SymbolTokenType
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTreeBuilder

class IfRule(override val parser: Parser): PreExpressionRule {
    override fun tryExpression(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos

        reader.hope(KeywordTokenType.If) ?: return null
        reader.hope(SymbolTokenType.ParenthesisOpen) ?: return null
        val condition = parser.requestExpression(reader, builder)
        reader.expect(SymbolTokenType.ParenthesisClose)

        val thenBranch = parseBlock(reader, parser, builder)

        val elseBranch = if (reader.hope(KeywordTokenType.Else) != null) {
            parseBlock(reader, parser, builder)
        } else null

        return builder.add(IfData(condition, thenBranch, elseBranch, reader.range(start)))
    }
}