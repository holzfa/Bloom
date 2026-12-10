package builtin.rules.expressions

import builtin.nodes.ExpressionView
import Parser
import ParserReader
import PostExpressionRule
import builtin.helpers.hasNewlineBefore
import builtin.nodes.expressions.IndexData
import builtin.tokentypes.SymbolTokenType
import entityTree.EntityId
import entityTree.EntityTreeBuilder

class IndexRule(override val parser: Parser): PostExpressionRule {
    override fun tryExpression(reader: ParserReader, expression: EntityId, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos
        if (reader.hasNewlineBefore()) return null

        reader.hope(SymbolTokenType.SquareOpen) ?: return null
        val index = parser.requestExpression(reader, builder) ?: return null
        reader.expect(SymbolTokenType.SquareClose)

        return builder.add(IndexData(expression, index, reader.range(start)))
    }
}