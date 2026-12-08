package builtin.nodes.expressions

import builtin.nodes.ExpressionView
import TextRange

data class MemberAccessExpression(
    val parent: ExpressionView,
    val child: ExpressionView?,
    override val pos: TextRange
): ExpressionView