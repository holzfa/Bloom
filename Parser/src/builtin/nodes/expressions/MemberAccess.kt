package builtin.nodes.expressions

import builtin.nodes.ExpressionView
import TextRange
import builtin.nodes.ExpressionData
import entityTree.EntityId
import entityTree.EntityTree
import entityTree.view

data class MemberAccessData(
    val parent: EntityId,
    val child: EntityId?,
    override val pos: TextRange
): ExpressionData {
    override fun view(id: EntityId, tree: EntityTree) = MemberAccessView(id, tree)
}
class MemberAccessView(id: EntityId, tree: EntityTree): ExpressionView<MemberAccessData>(id, tree) {
    val parent get() = tree.view<ExpressionView<*>>(data.parent)
    val child get() = data.child?.let { tree.view<ExpressionView<*>>(it) }
}
