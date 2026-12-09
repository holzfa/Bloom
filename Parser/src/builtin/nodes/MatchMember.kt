package builtin.nodes

import TextRange

data class MatchMember(
    val pattern: ExpressionView?,
    val body: BlockData?,
    override val pos: TextRange
): ExpressionView