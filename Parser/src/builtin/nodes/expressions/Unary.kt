package builtin.nodes.expressions

import builtin.nodes.ExpressionView
import TextRange
import builtin.nodes.ExpressionData
import builtin.nodes.UnaryOperator
import entityTree.EntityId
import entityTree.EntityTree
import entityTree.view

data class UnaryData(
    val operand: EntityId,
    val operator: UnaryOperator,
    val isPostFix: Boolean,
    override val pos: TextRange
): ExpressionData {
    override fun view(id: EntityId, tree: EntityTree) = UnaryView(id, tree)
}
class UnaryView(id: EntityId, tree: EntityTree): ExpressionView<UnaryData>(id, tree) {
    val operand get() = tree.view<ExpressionView<*>>(data.operand)
    val operator get() = data.operator
    val isPostFix get() = data.isPostFix
}
