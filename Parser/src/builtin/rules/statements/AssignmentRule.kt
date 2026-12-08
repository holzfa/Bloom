package builtin.rules.statements

import Parser
import ParserReader
import builtin.nodes.StatementNode
import StatementRule
import builtin.helpers.parseAssignmentMod
import builtin.nodes.statements.AssignmentStatement
import entityTree.EntityTree

class AssignmentRule(override val parser: Parser): StatementRule {
    override fun tryStatement(reader: ParserReader, tree: EntityTree): StatementNode? {
        val start = reader.currentPos

        val operand = parser.requestExpression(reader) ?: return null
        val mod = parseAssignmentMod(reader) ?: return null
        val value = parser.requestExpression(reader)

        return AssignmentStatement(operand, mod, value, reader.range(start), tree.uniqueId())
    }
}