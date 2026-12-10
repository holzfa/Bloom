package builtin.nodes.expressions

import builtin.nodes.ExpressionView
import TextRange
import builtin.nodes.ExpressionData
import entityTree.EntityId
import entityTree.EntityTree
import entityTree.view

data class RangeData(
    val from: EntityId?,
    val to: EntityId?,
    override val pos: TextRange
): ExpressionData {
    override fun view(id: EntityId, tree: EntityTree) = RangeView(id, tree)
}
class RangeView(id: EntityId, tree: EntityTree): ExpressionView<RangeData>(id, tree) {
    val from get() = data.from?.let { tree.view<ExpressionView<*>>(it) }
    val to get() = data.to?.let { tree.view<ExpressionView<*>>(it) }
}
