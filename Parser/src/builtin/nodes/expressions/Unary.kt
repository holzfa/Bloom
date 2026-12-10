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
import builtin.nodes.UnaryOperator
import entityTree.EntityId
import entityTree.EntityTree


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
