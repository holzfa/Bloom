package io.holzfa.bloom.parser.builtin.builtin.rules.expressions

import io.holzfa.bloom.parser.builtin.Parser
import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.parser.builtin.PostExpressionRule
import io.holzfa.bloom.parser.builtin.builtin.helpers.hasNewlineBefore
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseBlock
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseExpressionList
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseString
import io.holzfa.bloom.parser.builtin.builtin.nodes.expressions.CallData
import io.holzfa.bloom.lexer.builtin.tokentypes.SymbolTokenType
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTreeBuilder

class CallRule(override val parser: Parser): PostExpressionRule {
    override fun tryExpression(reader: ParserReader, expression: EntityId, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos
        if (reader.hasNewlineBefore()) return null

        val generics = if (reader.isNext(SymbolTokenType.LessThan)) {
            parseGenerics(reader) ?: return null
        } else null

        val params = parseExpressionList(
            SymbolTokenType.ParenthesisOpen,
            SymbolTokenType.ParenthesisClose,
            reader,
            parser,
            builder
        )

        // Trailing lambda, only a braced block is allowed here
        val body = parseBlock(reader, parser, builder, bracedOnly = true)

        // Only return if the function call uses either parameters/parentheses or a trailing block
        return if (params != null || body != null) {
            builder.add(CallData(expression, generics, params, body, reader.range(start)))
        } else null
    }

    private fun parseGenerics(reader: ParserReader): List<String>? {
        reader.hope(SymbolTokenType.LessThan) ?: return null

        val generics = mutableListOf<String>()
        do {
            generics.add(parseString(reader) ?: return null)
        } while (reader.hope(SymbolTokenType.Comma) != null)

        reader.hope(SymbolTokenType.GreaterThan) ?: return null
        return generics
    }
}