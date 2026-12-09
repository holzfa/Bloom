package builtin.nodes.declarations

import builtin.nodes.DeclarationView
import TextRange
import builtin.nodes.DeclarationData
import builtin.nodes.IdentifierPath
import entityTree.EntityId
import entityTree.EntityList
import entityTree.EntityTree
import entityTree.view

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
