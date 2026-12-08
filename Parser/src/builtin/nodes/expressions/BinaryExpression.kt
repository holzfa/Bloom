package builtin.nodes.expressions

import builtin.nodes.ExpressionView
import TextRange
import builtin.nodes.BinaryOperator

data class BinaryExpression(
    val left: ExpressionView,
    val operator: BinaryOperator,
    val right: ExpressionView?,
    override val pos: TextRange
): ExpressionView