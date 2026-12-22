package io.holzfa.bloom.parser.builtin.builtin.rules.expressions

import io.holzfa.bloom.parser.builtin.Parser
import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.parser.builtin.PreExpressionRule
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseIdentifier
import io.holzfa.bloom.parser.builtin.builtin.nodes.expressions.IdentifierData
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTreeBuilder

class IdentifierRule(override val parser: Parser): PreExpressionRule {
    override fun tryExpression(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos

        val identifier = parseIdentifier(reader) ?: return null

        return builder.add(IdentifierData(identifier, reader.range(start)))
    }
}