package builtin.nodes.types

import TextRange
import builtin.nodes.TypeView
import builtin.nodes.Identifier
import builtin.nodes.TypeData
import entityTree.EntityId
import entityTree.EntityTree

data class ScalarTypeData(
    val name: Identifier,
    override val isNullable: Boolean,
    override val pos: TextRange
): TypeData {
    override fun view(id: EntityId, tree: EntityTree) = ScalarTypeView(id, tree)
}
class ScalarTypeView(id: EntityId, tree: EntityTree): TypeView<ScalarTypeData>(id, tree) {
    val name get() = data.name
    val isNullable get() = data.isNullable
}
