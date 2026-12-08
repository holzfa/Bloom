package builtin.nodes

import TextRange
import entityTree.EntityId
import entityTree.EntityTree

data class PropertyAccessorData(
    val body: EntityId?,
    override val pos: TextRange
): AstData
class PropertyAccessorView(override val id: EntityId, override val tree: EntityTree): AstView<PropertyAccessorData> {
    val body get() = data.body?.let { tree[it] as BlockData }
}