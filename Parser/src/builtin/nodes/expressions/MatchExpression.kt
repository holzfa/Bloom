package builtin.nodes.expressions

import builtin.nodes.ExpressionView
import TextRange
import builtin.nodes.BlockData

data class MatchExpression(
    val target: ExpressionView?,
    val members: EntityList<MatchMember>,
    val default: BlockData?,
    override val pos: TextRange
): ExpressionView

data class MatchMember(
    val pattern: ExpressionView?,
    val body: BlockData?,
    override val pos: TextRange
): ExpressionView