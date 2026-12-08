package builtin.nodes.declarations

import builtin.nodes.DeclarationNode
import TextRange
import builtin.nodes.ImplementationNode
import builtin.nodes.Modifier
import builtin.nodes.Parameter
import entityTree.EntityId

data class EnumDeclaration(
    val modifiers: Set<Modifier>,
    val name: String,
    val parameters: List<Parameter>?,
    val base: ImplementationNode?,
    val members: List<EnumMember>?,
    override val declarations: List<DeclarationNode>?,
    override val pos: TextRange,
    override val id: EntityId
): InstanceNode {
    override fun toString(): String =
        "enum $name" + if (!parameters.isNullOrEmpty())
            "(${parameters.joinToString()})"
        else ""
}