package builtin.nodes.expressions

import builtin.nodes.ExpressionView
import TextRange
import builtin.nodes.Identifier

data class IdentifierExpression(
    val identifier: Identifier,
    override val pos: TextRange
): ExpressionView
