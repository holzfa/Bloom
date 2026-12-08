package builtin.nodes.expressions

import builtin.nodes.ExpressionView
import TextRange

data class ArrayLiteralExpression(
    val elements: EntityList<ExpressionView>,
    override val pos: TextRange
): ExpressionView