package io.holzfa.bloom.parser.builtin.builtin.nodes.types

import io.holzfa.bloom.TextRange
import io.holzfa.bloom.parser.builtin.TypeView
import io.holzfa.bloom.parser.builtin.builtin.nodes.Identifier
import io.holzfa.bloom.parser.builtin.TypeData
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityList
import io.holzfa.bloom.entityTree.EntityTree


data class GenericTypeData(
    val name: Identifier,
    val genericTypes: EntityList,
    override val isNullable: Boolean,
    override val pos: TextRange
): TypeData {
    override fun view(id: EntityId, tree: EntityTree) = GenericTypeView(id, tree)
}
class GenericTypeView(id: EntityId, tree: EntityTree): TypeView<GenericTypeData>(id, tree) {
    val name get() = data.name
    val genericTypes get() = data.genericTypes.map { tree.view<TypeView<*>>(it) }
}
