package builtin.nodes.expressions

import builtin.nodes.ExpressionView
import TextRange
import builtin.nodes.UnaryOperator

data class UnaryExpression(
    val operand: ExpressionView,
    val operator: UnaryOperator,
    val isPostFix: Boolean,
    override val pos: TextRange
): ExpressionView