package builtin.nodes.statements

import builtin.nodes.ExpressionNode
import builtin.nodes.StatementNode
import TextRange
import builtin.nodes.TypeNode
import builtin.nodes.Identifier
import builtin.nodes.VariableModifier
import entityTree.EntityId

data class VariableStatement(
    val mod: VariableModifier,
    val name: Identifier,
    val type: TypeNode?,
    val initialValue: ExpressionNode?,
    override val pos: TextRange,
    override val id: EntityId
): StatementNode