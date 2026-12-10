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
import entityTree.EntityList
import entityTree.EntityTree


data class ModuleData(
    val path: IdentifierPath,
    val declarations: EntityList,
    override val pos: TextRange
): DeclarationData {
    override fun view(id: EntityId, tree: EntityTree) = ModuleView(id, tree)
}
class ModuleView(id: EntityId, tree: EntityTree): DeclarationView<ModuleData>(id, tree) {
    val path get() = data.path
    val declarations get() = data.declarations.map { tree.view<DeclarationView<*>>(it) }
}
