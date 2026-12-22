package io.holzfa.bloom.parser.builtin.builtin.rules.expressions

import io.holzfa.bloom.parser.builtin.Parser
import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.parser.builtin.PreExpressionRule
import io.holzfa.bloom.lexer.builtin.tokentypes.SymbolTokenType
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTreeBuilder

class BoxedRule(override val parser: Parser): PreExpressionRule {
    override fun tryExpression(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        reader.hope(SymbolTokenType.ParenthesisOpen) ?: return null
        val expr = parser.requestExpression(reader, builder)
        reader.expect(SymbolTokenType.ParenthesisClose)

        return expr
    }
}