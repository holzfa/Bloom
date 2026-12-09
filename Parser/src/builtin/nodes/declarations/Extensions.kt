package builtin.nodes.declarations

import builtin.nodes.DeclarationView
import TextRange
import builtin.nodes.DeclarationData
import builtin.nodes.TypeView
import entityTree.EntityId
import entityTree.EntityList
import entityTree.EntityTree
import entityTree.view

data class ExtensionsData(
    val targetType: EntityId,
    val declarations: EntityList?,
    override val pos: TextRange
): DeclarationData {
    override fun view(id: EntityId, tree: EntityTree) = ExtensionsView(id, tree)
}
class ExtensionsView(id: EntityId, tree: EntityTree): DeclarationView<ExtensionsData>(id, tree) {
    val targetType get() = tree.view<TypeView<*>>(data.targetType)
    val declarations get() = data.declarations?.map { tree.view<DeclarationView<*>>(it) }
}
