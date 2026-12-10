package builtin.nodes

import TextRange
import entityTree.EntityId
import entityTree.EntityList
import entityTree.EntityTree
import entityTree.view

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
