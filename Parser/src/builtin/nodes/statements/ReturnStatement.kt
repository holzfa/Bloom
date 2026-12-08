package builtin.nodes.statements

import builtin.nodes.ExpressionView
import builtin.nodes.StatementView
import TextRange

data class ReturnStatement(
    val value: ExpressionView?,
    override val pos: TextRange
): StatementView