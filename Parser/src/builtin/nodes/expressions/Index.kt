package builtin.nodes.expressions

import builtin.nodes.ExpressionView
import TextRange
import builtin.nodes.ExpressionData
import entityTree.EntityId
import entityTree.EntityTree
import entityTree.view

data class IndexData(
    val callee: EntityId,
    val index: EntityId,
    override val pos: TextRange
): ExpressionData {
    override fun view(id: EntityId, tree: EntityTree) = IndexView(id, tree)
}
class IndexView(id: EntityId, tree: EntityTree): ExpressionView<IndexData>(id, tree) {
    val callee get() = tree.view<ExpressionView<*>>(data.callee)
    val index get() = tree.view<ExpressionView<*>>(data.index)
}
