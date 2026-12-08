package builtin.rules.statements

import Parser
import ParserReader
import builtin.nodes.StatementNode
import StatementRule
import builtin.nodes.statements.ReturnStatement
import builtin.tokentypes.KeywordTokenType
import entityTree.EntityTree

class ReturnRule(override val parser: Parser): StatementRule {
    override fun tryStatement(reader: ParserReader, tree: EntityTree): StatementNode? {
        val start = reader.currentPos

        if (reader.hope(KeywordTokenType.Return) == null) return null
        val expr = parser.requestExpression(reader)

        return ReturnStatement(expr, reader.range(start), tree.uniqueId())
    }
}