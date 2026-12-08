package builtin.nodes.declarations

import builtin.nodes.DeclarationNode
import builtin.nodes.ExpressionNode
import TextRange
import builtin.nodes.TypeNode
import builtin.nodes.Identifier
import builtin.nodes.Modifier
import builtin.nodes.VariableModifier
import entityTree.EntityId

data class VariableDeclaration(
    val modifiers: Set<Modifier>,
    val kind: VariableModifier,
    val name: Identifier,
    val type: TypeNode?,
    val initializer: ExpressionNode?,
    override val pos: TextRange,
    override val id: EntityId
): DeclarationNode {
    override fun toString(): String =
        "$kind $name"
}