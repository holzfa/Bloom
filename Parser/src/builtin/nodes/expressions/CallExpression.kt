package builtin.nodes.expressions

import builtin.nodes.ExpressionNode
import TextRange
import builtin.nodes.Block
import builtin.nodes.Identifier
import entityTree.EntityId

data class CallExpression(
    val callee: ExpressionNode,
    val generics: List<Identifier>?,
    val parameters: List<ExpressionNode>?,
    val body: Block?,
    override val pos: TextRange,
    override val id: EntityId
): ExpressionNode
