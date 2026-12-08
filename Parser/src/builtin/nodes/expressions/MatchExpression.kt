package builtin.nodes.expressions

import builtin.nodes.ExpressionNode
import TextRange
import builtin.nodes.Block
import entityTree.EntityId

data class MatchExpression(
    val target: ExpressionNode?,
    val members: List<MatchMember>,
    val default: Block?,
    override val pos: TextRange,
    override val id: EntityId
): ExpressionNode

data class MatchMember(
    val pattern: ExpressionNode?,
    val body: Block?,
    override val pos: TextRange,
    override val id: EntityId
): ExpressionNode