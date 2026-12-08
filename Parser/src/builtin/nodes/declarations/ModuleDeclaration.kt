package builtin.nodes.declarations

import builtin.nodes.DeclarationNode
import TextRange
import builtin.nodes.IdentifierPath
import entityTree.EntityId

data class ModuleDeclaration(
    val path: IdentifierPath,
    val declarations: List<DeclarationNode>,
    override val pos: TextRange,
    override val id: EntityId
): DeclarationNode {
    override fun toString(): String = "module $path"
}