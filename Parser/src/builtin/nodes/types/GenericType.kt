package builtin.nodes.types

import io.holzfa.bloom.TextRange
import TypeView
import builtin.nodes.Identifier
import TypeData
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
