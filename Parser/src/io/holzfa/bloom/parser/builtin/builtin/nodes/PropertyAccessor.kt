package io.holzfa.bloom.parser.builtin.builtin.nodes

import io.holzfa.bloom.TextRange
import io.holzfa.bloom.parser.builtin.AstData
import io.holzfa.bloom.parser.builtin.AstView
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTree


data class PropertyAccessorData(
    val body: EntityId?,
    override val pos: TextRange
): AstData {
    override fun view(id: EntityId, tree: EntityTree) = PropertyAccessorView(id, tree)
}
class PropertyAccessorView(id: EntityId, tree: EntityTree): AstView<PropertyAccessorData>(id, tree) {
    val body get() = data.body?.let { tree.view<BlockView>(it) }
}
