package builtin.nodes.statements

import builtin.nodes.ExpressionView
import builtin.nodes.StatementView
import TextRange
import builtin.nodes.BlockData

data class WhileStatement(
    val condition: ExpressionView?,
    val body: BlockData?,
    override val pos: TextRange
): StatementView