package builtin.nodes.expressions

import builtin.nodes.ExpressionNode
import TextRange
import builtin.nodes.LiteralType
import entityTree.EntityId

data class LiteralExpression(
    val type: LiteralType,
    val textRepresentation: String,
    override val pos: TextRange,
    override val id: EntityId
): ExpressionNode