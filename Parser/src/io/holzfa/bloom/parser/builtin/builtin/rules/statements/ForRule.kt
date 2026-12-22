package io.holzfa.bloom.parser.builtin.builtin.rules.statements

import io.holzfa.bloom.parser.builtin.Parser
import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.parser.builtin.StatementRule
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseBlock
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseIdentifier
import io.holzfa.bloom.parser.builtin.builtin.nodes.statements.ForData
import io.holzfa.bloom.lexer.builtin.tokentypes.KeywordTokenType
import io.holzfa.bloom.lexer.builtin.tokentypes.SymbolTokenType
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTreeBuilder

class ForRule(override val parser: Parser): StatementRule {
    override fun tryStatement(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos
        reader.hope(KeywordTokenType.For) ?: return null

        reader.expect(SymbolTokenType.ParenthesisOpen)
        val itemName = parseIdentifier(reader)
        reader.expect(KeywordTokenType.In)
        val collection = parser.requestExpression(reader, builder)
        reader.expect(SymbolTokenType.ParenthesisClose)

        val body = parseBlock(reader, parser, builder, bracedOnly = true)

        return builder.add(ForData(itemName, collection, body, reader.range(start)))
    }
}