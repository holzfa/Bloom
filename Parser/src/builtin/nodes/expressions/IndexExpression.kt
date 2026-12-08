package builtin.nodes.expressions

import builtin.nodes.ExpressionNode
import TextRange
import entityTree.EntityId

data class IndexExpression(
    val callee: ExpressionNode,
    val index: ExpressionNode,
    override val pos: TextRange,
    override val id: EntityId
): ExpressionNode
