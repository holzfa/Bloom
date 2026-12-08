package builtin.nodes.statements

import builtin.nodes.ExpressionNode
import builtin.nodes.StatementNode
import TextRange
import entityTree.EntityId

data class ExpressionStatement(
    val expr: ExpressionNode,
    override val pos: TextRange,
    override val id: EntityId
): StatementNode