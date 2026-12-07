package builtin.nodes.declarations

import DeclarationNode
import TextRange
import builtin.nodes.*

data class ClassDeclaration(
    val modifiers: Set<Modifier>,
    val name: String,
    val generics: List<GenericNode>?,
    val parameters: List<Parameter>?,
    val bases: List<ImplementationNode>?,
    override val declarations: List<DeclarationNode>?,
    override val pos: TextRange
): InstanceNode {
    override fun toString(): String =
        "class $name" + if (!generics.isNullOrEmpty())
            "<${generics.joinToString()}>"
            else ""
}