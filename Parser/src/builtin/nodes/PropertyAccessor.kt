package builtin.nodes

import TextRange
import entityTree.EntityId
import entityTree.EntityTree
import entityTree.view

data class PropertyAccessorData(
    val body: EntityId?,
    override val pos: TextRange
): AstData {
    override fun view(id: EntityId, tree: EntityTree) = PropertyAccessorView(id, tree)
}
class PropertyAccessorView(id: EntityId, tree: EntityTree): AstView<PropertyAccessorData>(id, tree) {
    val body get() = data.body?.let { tree.view<BlockView>(it) }
}
