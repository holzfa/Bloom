package builtin.nodes.declarations

import TextRange
import builtin.nodes.DeclarationData
import builtin.nodes.DeclarationView
import builtin.nodes.IdentifierPath
import entityTree.EntityId
import entityTree.EntityTree

data class ImportData(
    val path: IdentifierPath,
    val selection: List<String>?,
    override val pos: TextRange
): DeclarationData
class ImportView(override val id: EntityId, override val tree: EntityTree): DeclarationView<ImportData> {
    val path get() = data.path
    val selection get() = data.selection
}
