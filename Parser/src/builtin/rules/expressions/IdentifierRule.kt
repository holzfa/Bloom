package builtin.rules.expressions

import builtin.nodes.ExpressionView
import Parser
import ParserReader
import PreExpressionRule
import builtin.helpers.parseIdentifier
import builtin.nodes.expressions.IdentifierData
import entityTree.EntityId
import entityTree.EntityTreeBuilder

class IdentifierRule(override val parser: Parser): PreExpressionRule {
    override fun tryExpression(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos

        val identifier = parseIdentifier(reader) ?: return null

        return builder.add(IdentifierData(identifier, reader.range(start)))
    }
}