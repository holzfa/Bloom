package builtin.nodes.expressions

import builtin.nodes.ExpressionView
import TextRange

data class RangeExpression(
    val from: ExpressionView?,
    val to: ExpressionView?,
    override val pos: TextRange
): ExpressionView
