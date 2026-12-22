package io.holzfa.bloom.parser.builtin.builtin.nodes.declarations

import io.holzfa.bloom.TextRange
import io.holzfa.bloom.parser.builtin.builtin.nodes.ImplementationView
import io.holzfa.bloom.parser.builtin.builtin.nodes.Modifier
import io.holzfa.bloom.parser.builtin.builtin.nodes.ParameterView
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityList
import io.holzfa.bloom.entityTree.EntityTree

import kotlin.let

data class EnumData(
    val modifiers: Set<Modifier>,
    override val name: String,
    val parameters: EntityList?,
    val base: EntityId?,
    val members: EntityList?,
    override val declarations: EntityList?,
    override val pos: TextRange
): InstanceData {
    override fun view(id: EntityId, tree: EntityTree) = EnumView(id, tree)
}
class EnumView(id: EntityId, tree: EntityTree): InstanceView<EnumData>(id, tree) {
    val modifiers get() = data.modifiers
    val parameters get() = data.parameters?.map { tree.view<ParameterView>(it) }
    val base get() = data.base?.let { tree.view<ImplementationView>(it) }
    val members get() = data.members?.map { tree.view<EnumMemberView>(it) }
}
