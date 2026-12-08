package builtin.nodes.declarations

import builtin.nodes.DeclarationNode
import TextRange
import builtin.nodes.*
import entityTree.EntityId

data class StructDeclaration(
    val modifiers: Set<Modifier>,
    val name: String,
    val generics: List<GenericNode>?,
    val parameters: List<Parameter>?,
    val bases: List<ImplementationNode>?,
    override val declarations: List<DeclarationNode>?,
    override val pos: TextRange,
    override val id: EntityId
): InstanceNode {
    override fun toString(): String =
        "struct $name" + if (!generics.isNullOrEmpty())
            "<${generics.joinToString()}>"
        else ""
}