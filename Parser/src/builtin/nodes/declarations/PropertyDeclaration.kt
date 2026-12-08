package builtin.nodes.declarations

import builtin.nodes.DeclarationNode
import builtin.nodes.ExpressionNode
import TextRange
import builtin.nodes.TypeNode
import builtin.nodes.DeclarationName
import builtin.nodes.Modifier
import builtin.nodes.PropertyAccessor
import entityTree.EntityId

data class PropertyDeclaration(
    val modifiers: Set<Modifier>,
    val name: DeclarationName?,
    val type: TypeNode?,
    val getter: PropertyAccessor?,
    val setter: PropertyAccessor?,
    val initializer: ExpressionNode?,
    override val pos: TextRange,
    override val id: EntityId
): DeclarationNode {
    override fun toString(): String =
        "prop $name" + if (type != null) ": $type" else ""
}