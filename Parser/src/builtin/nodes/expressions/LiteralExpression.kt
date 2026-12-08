package builtin.nodes.expressions

import builtin.nodes.ExpressionView
import TextRange
import builtin.nodes.LiteralType

data class LiteralExpression(
    val type: LiteralType,
    val textRepresentation: String,
    override val pos: TextRange
): ExpressionView