package builtin.nodes.expressions

import TextRange
import AstData
import AstView
import DeclarationData
import DeclarationView
import StatementData
import StatementView
import ExpressionData
import ExpressionView
import entityTree.EntityId
import entityTree.EntityTree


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
