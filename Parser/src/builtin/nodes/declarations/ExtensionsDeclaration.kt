package builtin.nodes.declarations

import builtin.nodes.DeclarationNode
import TextRange
import builtin.nodes.TypeNode
import entityTree.EntityId

data class ExtensionsDeclaration(
    val targetType: TypeNode,
    val declarations: List<DeclarationNode>?,
    override val pos: TextRange,
    override val id: EntityId
): DeclarationNode {
    override fun toString(): String =
        "extensions $targetType"
}