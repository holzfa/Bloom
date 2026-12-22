package builtin.rules.expressions

import Parser
import ParserReader
import PreExpressionRule
import builtin.helpers.parseBlock
import builtin.nodes.expressions.IfData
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