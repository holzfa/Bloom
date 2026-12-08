package builtin.nodes.statements

import builtin.nodes.ExpressionView
import builtin.nodes.StatementView
import TextRange
import builtin.nodes.BlockData
import builtin.nodes.Identifier

data class ForStatement(
    val itemName: Identifier?,
    val collection: ExpressionView?,
    val body: BlockData?,
    override val pos: TextRange
): StatementView