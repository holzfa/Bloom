package builtin.nodes.statements

import builtin.nodes.ExpressionView
import builtin.nodes.StatementView
import TextRange

data class ExpressionStatement(
    val expr: ExpressionView,
    override val pos: TextRange
): StatementView