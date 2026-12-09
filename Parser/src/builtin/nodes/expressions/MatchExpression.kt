package builtin.nodes.expressions

import builtin.nodes.ExpressionView
import TextRange
import builtin.nodes.BlockData
import builtin.nodes.MatchMember

data class MatchExpression(
    val target: ExpressionView?,
    val members: EntityList<MatchMember>,
    val default: BlockData?,
    override val pos: TextRange
): ExpressionView