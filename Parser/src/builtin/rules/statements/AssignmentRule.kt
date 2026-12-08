package builtin.rules.statements

import Parser
import ParserReader
import builtin.nodes.StatementView
import StatementRule
import builtin.helpers.parseAssignmentMod
import builtin.nodes.statements.AssignmentStatement
import entityTree.EntityTreeBuilder

class AssignmentRule(override val parser: Parser): StatementRule {
    override fun tryStatement(reader: ParserReader, builder: EntityTreeBuilder): StatementView? {
        val start = reader.currentPos

        val operand = parser.requestExpression(reader) ?: return null
        val mod = parseAssignmentMod(reader) ?: return null
        val value = parser.requestExpression(reader)

        return AssignmentStatement(operand, mod, value, reader.range(start))
    }
}