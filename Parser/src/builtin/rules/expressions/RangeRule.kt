package builtin.rules.expressions

import builtin.nodes.ExpressionView
import Parser
import ParserReader
import PostExpressionRule
import builtin.nodes.expressions.RangeData
import builtin.tokentypes.SymbolTokenType
import entityTree.EntityId
import entityTree.EntityTreeBuilder

class RangeRule(override val parser: Parser): PostExpressionRule {
    override fun tryExpression(reader: ParserReader, expression: EntityId, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos

        reader.hope(SymbolTokenType.Range) ?: return null
        val to = parser.requestExpression(reader, builder)

        return builder.add(RangeData(expression, to, reader.range(start)))
    }
}