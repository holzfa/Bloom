package builtin.nodes.expressions

import builtin.nodes.ExpressionNode
import TextRange
import entityTree.EntityId

data class RangeExpression(
    val from: ExpressionNode?,
    val to: ExpressionNode?,
    override val pos: TextRange,
    override val id: EntityId
): ExpressionNode
