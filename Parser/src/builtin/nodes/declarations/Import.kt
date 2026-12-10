package builtin.nodes.declarations

import TextRange
import AstData
import AstView
import DeclarationData
import DeclarationView
import StatementData
import StatementView
import ExpressionData
import ExpressionView
import builtin.nodes.IdentifierPath
import entityTree.EntityId
import entityTree.EntityTree

data class ImportData(
    val path: IdentifierPath,
    val selection: List<String>?,
    override val pos: TextRange
): DeclarationData {
    override fun view(id: EntityId, tree: EntityTree) = ImportView(id, tree)
}
class ImportView(id: EntityId, tree: EntityTree): DeclarationView<ImportData>(id, tree) {
    val path get() = data.path
    val selection get() = data.selection
}
