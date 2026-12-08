package builtin.nodes.expressions

import builtin.nodes.ExpressionView
import TextRange
import builtin.nodes.BlockData

data class IfExpression(
    val condition: ExpressionView?,
    val thenBranch: BlockData?,
    val elseBranch: BlockData?,
    override val pos: TextRange
): ExpressionView
