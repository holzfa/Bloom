package builtin.nodes.types

import TextRange
import builtin.nodes.TypeView
import builtin.nodes.Identifier
import builtin.nodes.TypeData
import entityTree.EntityId
import entityTree.EntityList
import entityTree.EntityTree
import entityTree.view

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
    val isNullable get() = data.isNullable
}
