package builtin.nodes.declarations

import builtin.nodes.DeclarationNode
import TextRange
import entityTree.EntityId

data class ComplementObjectDeclaration(
    val declarations: List<DeclarationNode>?,
    override val pos: TextRange,
    override val id: EntityId
): DeclarationNode {
    override fun toString(): String = "complement object"
}