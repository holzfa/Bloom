package builtin.nodes

import io.holzfa.bloom.TextRange
import AstData
import AstView
import ExpressionView
import TypeView
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityList
import io.holzfa.bloom.entityTree.EntityTree


data class ImplementationData(
    val type: EntityId,
    val parameters: EntityList?,
    override val pos: TextRange
): AstData {
    override fun view(id: EntityId, tree: EntityTree) = ImplementationView(id, tree)
}
class ImplementationView(id: EntityId, tree: EntityTree): AstView<ImplementationData>(id, tree) {
    val type get() = data.type.let { tree.view<TypeView<*>>(it) }
    val parameters get() = data.parameters?.map { tree.view<ExpressionView<*>>(it) }
}
