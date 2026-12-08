package builtin.nodes.declarations

import builtin.nodes.DeclarationNode
import TextRange
import builtin.nodes.Identifier
import builtin.nodes.IdentifierPath
import entityTree.EntityId

data class ImportDeclaration(
    val path: IdentifierPath,
    val selection: List<Identifier>?,
    override val pos: TextRange,
    override val id: EntityId
): DeclarationNode {
    override fun toString(): String =
        if (selection == null) "import $path"
        else "from $path import ${selection.joinToString()}"
}