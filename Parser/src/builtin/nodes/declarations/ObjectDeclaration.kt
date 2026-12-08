package builtin.nodes.declarations

import builtin.nodes.DeclarationNode
import TextRange
import builtin.nodes.ImplementationNode
import builtin.nodes.Modifier
import entityTree.EntityId

data class ObjectDeclaration(
    val modifiers: Set<Modifier>,
    val name: String,
    val bases: List<ImplementationNode>?,
    override val declarations: List<DeclarationNode>?,
    override val pos: TextRange,
    override val id: EntityId
): InstanceNode {
    override fun toString(): String = "object $name"
}