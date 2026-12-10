package builtin.rules.statements

import Parser
import ParserReader
import builtin.nodes.StatementView
import StatementRule
import builtin.helpers.parseAssignmentMod
import builtin.nodes.statements.AssignmentData
import entityTree.EntityId
import entityTree.EntityTreeBuilder

class AssignmentRule(override val parser: Parser): StatementRule {
    override fun tryStatement(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos

        val operand = parser.requestExpression(reader, builder) ?: return null
        val mod = parseAssignmentMod(reader) ?: return null
        val value = parser.requestExpression(reader, builder)

        return builder.add(AssignmentData(operand, mod, value, reader.range(start)))
    }
}