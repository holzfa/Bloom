package builtin.nodes.statements

import builtin.nodes.ExpressionView
import builtin.nodes.StatementData
import builtin.nodes.StatementView
import TextRange
import entityTree.EntityId
import entityTree.EntityTree
import entityTree.view

data class ExpressionStatementData(
    val expr: EntityId,
    override val pos: TextRange
): StatementData {
    override fun view(id: EntityId, tree: EntityTree) = ExpressionStatementView(id, tree)
}
class ExpressionStatementView(id: EntityId, tree: EntityTree): StatementView<ExpressionStatementData>(id, tree) {
    val expr get() = tree.view<ExpressionView<*>>(data.expr)
}
