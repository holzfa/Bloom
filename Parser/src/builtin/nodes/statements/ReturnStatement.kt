package builtin.nodes.statements

import builtin.nodes.ExpressionNode
import builtin.nodes.StatementNode
import TextRange
import entityTree.EntityId

data class ReturnStatement(
    val value: ExpressionNode?,
    override val pos: TextRange,
    override val id: EntityId
): StatementNode