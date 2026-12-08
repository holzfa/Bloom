package builtin.nodes.statements

import builtin.nodes.ExpressionNode
import builtin.nodes.StatementNode
import TextRange
import builtin.nodes.AssignmentModifier
import entityTree.EntityId

data class AssignmentStatement(
    val location: ExpressionNode?,
    val mod: AssignmentModifier,
    val value: ExpressionNode?,
    override val pos: TextRange,
    override val id: EntityId
): StatementNode
