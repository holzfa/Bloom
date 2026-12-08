package builtin.nodes.expressions

import builtin.nodes.ExpressionNode
import TextRange
import builtin.nodes.UnaryOperator
import entityTree.EntityId

data class UnaryExpression(
    val operand: ExpressionNode,
    val operator: UnaryOperator,
    val isPostFix: Boolean,
    override val pos: TextRange,
    override val id: EntityId
): ExpressionNode