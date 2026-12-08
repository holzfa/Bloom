package builtin.nodes

import TextRange
import entityTree.EntityId

data class ImplementationNode(
    val type: TypeNode,
    val parameters: List<ExpressionNode>?,
    override val pos: TextRange,
    override val id: EntityId
): AstNode