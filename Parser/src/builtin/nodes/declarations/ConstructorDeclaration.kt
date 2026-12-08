package builtin.nodes.declarations

import builtin.nodes.DeclarationNode
import TextRange
import builtin.nodes.Block
import builtin.nodes.Modifier
import builtin.nodes.Parameter
import entityTree.EntityId

data class ConstructorDeclaration(
    val modifiers: Set<Modifier>,
    val parameters: List<Parameter>?,
    val body: Block?,
    override val pos: TextRange,
    override val id: EntityId
): DeclarationNode {
    override fun toString(): String =
        "constructor" + if (!parameters.isNullOrEmpty())
            "(${parameters.joinToString()})"
        else ""
}