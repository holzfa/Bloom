package builtin.nodes.expressions

import builtin.nodes.ExpressionNode
import TextRange
import builtin.nodes.Identifier
import entityTree.EntityId

data class IdentifierExpression(
    val identifier: Identifier,
    override val pos: TextRange,
    override val id: EntityId
): ExpressionNode
