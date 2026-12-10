package builtin.nodes.expressions

import TextRange
import builtin.nodes.BinaryOperator
import builtin.nodes.ExpressionData
import builtin.nodes.ExpressionView
import entityTree.EntityId
import entityTree.EntityTree
import entityTree.view

data class BinaryData(
    val left: EntityId,
    val operator: BinaryOperator,
    val right: EntityId?,
    override val pos: TextRange
): ExpressionData {
    override fun view(id: EntityId, tree: EntityTree) = BinaryView(id, tree)
}
class BinaryView(id: EntityId, tree: EntityTree): ExpressionView<BinaryData>(id, tree) {
    val operator get() = data.operator
    val left get() = tree.view<ExpressionView<*>>(data.left)
    val right get() = data.right?.let { tree.view<ExpressionView<*>>(it) }
}
