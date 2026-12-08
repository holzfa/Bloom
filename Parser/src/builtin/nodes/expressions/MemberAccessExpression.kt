package builtin.nodes.expressions

import builtin.nodes.ExpressionNode
import TextRange
import entityTree.EntityId

data class MemberAccessExpression(
    val parent: ExpressionNode,
    val child: ExpressionNode?,
    override val pos: TextRange,
    override val id: EntityId
): ExpressionNode