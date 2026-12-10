package builtin.rules.statements

import Parser
import ParserReader
import builtin.nodes.StatementView
import StatementRule
import builtin.nodes.statements.ReturnData
import builtin.tokentypes.KeywordTokenType
import entityTree.EntityId
import entityTree.EntityTreeBuilder

class ReturnRule(override val parser: Parser): StatementRule {
    override fun tryStatement(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos

        if (reader.hope(KeywordTokenType.Return) == null) return null
        val expr = parser.requestExpression(reader, builder)

        return builder.add(ReturnData(expr, reader.range(start)))
    }
}