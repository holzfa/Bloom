package builtin.nodes.statements

import builtin.nodes.ExpressionView
import builtin.nodes.StatementView
import TextRange
import builtin.nodes.TypeView
import builtin.nodes.Identifier
import builtin.nodes.VariableModifier

data class VariableStatement(
    val mod: VariableModifier,
    val name: Identifier,
    val type: TypeView?,
    val initialValue: ExpressionView?,
    override val pos: TextRange
): StatementView