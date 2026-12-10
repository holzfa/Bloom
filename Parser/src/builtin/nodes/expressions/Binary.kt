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
import builtin.nodes.BinaryOperator
import entityTree.EntityId
import entityTree.EntityTree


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
