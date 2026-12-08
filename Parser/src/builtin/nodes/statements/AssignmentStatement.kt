package builtin.nodes.statements

import builtin.nodes.ExpressionView
import builtin.nodes.StatementView
import TextRange
import builtin.nodes.AssignmentModifier

data class AssignmentStatement(
    val location: ExpressionView?,
    val mod: AssignmentModifier,
    val value: ExpressionView?,
    override val pos: TextRange
): StatementView
