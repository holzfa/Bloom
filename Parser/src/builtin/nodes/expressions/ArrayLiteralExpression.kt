package builtin.nodes.expressions

import builtin.nodes.ExpressionNode
import TextRange
import entityTree.EntityId

data class ArrayLiteralExpression(
    val elements: List<ExpressionNode>,
    override val pos: TextRange,
    override val id: EntityId
): ExpressionNode