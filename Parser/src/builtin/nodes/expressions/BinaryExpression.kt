package builtin.nodes.expressions

import builtin.nodes.ExpressionNode
import TextRange
import builtin.nodes.BinaryOperator
import entityTree.EntityId

data class BinaryExpression(
    val left: ExpressionNode,
    val operator: BinaryOperator,
    val right: ExpressionNode?,
    override val pos: TextRange,
    override val id: EntityId
): ExpressionNode