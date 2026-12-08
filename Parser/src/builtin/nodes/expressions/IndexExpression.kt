package builtin.nodes.expressions

import builtin.nodes.ExpressionView
import TextRange

data class IndexExpression(
    val callee: ExpressionView,
    val index: ExpressionView,
    override val pos: TextRange
): ExpressionView
