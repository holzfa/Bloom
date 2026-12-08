package builtin.nodes.expressions

import builtin.nodes.ExpressionNode
import TextRange
import builtin.nodes.Block
import entityTree.EntityId

data class IfExpression(
    val condition: ExpressionNode?,
    val thenBranch: Block?,
    val elseBranch: Block?,
    override val pos: TextRange,
    override val id: EntityId
): ExpressionNode
