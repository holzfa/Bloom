package io.holzfa.bloom.parser.builtin.builtin.nodes.declarations

import io.holzfa.bloom.TextRange
import io.holzfa.bloom.parser.builtin.builtin.nodes.ImplementationView
import io.holzfa.bloom.parser.builtin.builtin.nodes.Modifier
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityList
import io.holzfa.bloom.entityTree.EntityTree


data class ObjectData(
    val modifiers: Set<Modifier>,
    override val name: String,
    val bases: EntityList?,
    override val declarations: EntityList?,
    override val pos: TextRange
): InstanceData {
    override fun view(id: EntityId, tree: EntityTree) = ObjectView(id, tree)
}
class ObjectView(id: EntityId, tree: EntityTree): InstanceView<ObjectData>(id, tree) {
    val modifiers get() = data.modifiers
    val bases get() = data.bases?.map { tree.view<ImplementationView>(it) }
}
