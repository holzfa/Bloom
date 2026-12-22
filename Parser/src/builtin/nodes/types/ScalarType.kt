package builtin.nodes.types

import io.holzfa.bloom.TextRange
import TypeView
import builtin.nodes.Identifier
import TypeData
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTree

data class ScalarTypeData(
    val name: Identifier,
    override val isNullable: Boolean,
    override val pos: TextRange
): TypeData {
    override fun view(id: EntityId, tree: EntityTree) = ScalarTypeView(id, tree)
}
class ScalarTypeView(id: EntityId, tree: EntityTree): TypeView<ScalarTypeData>(id, tree) {
    val name get() = data.name
}
