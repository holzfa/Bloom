package builtin.nodes.declarations

import DeclarationNode
import TextRange
import builtin.nodes.Identifier
import builtin.nodes.ImplementationNode
import builtin.nodes.Modifier

data class ObjectDeclaration(
    val modifiers: Set<Modifier>,
    val name: String,
    val bases: List<ImplementationNode>?,
    override val declarations: List<DeclarationNode>?,
    override val pos: TextRange
): InstanceNode {
    override fun toString(): String = "object $name"
}