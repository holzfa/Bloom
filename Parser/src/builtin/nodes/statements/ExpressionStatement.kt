package builtin.nodes.statements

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


data class ExpressionStatementData(
    val expr: EntityId,
    override val pos: TextRange
): StatementData {
    override fun view(id: EntityId, tree: EntityTree) = ExpressionStatementView(id, tree)
}
class ExpressionStatementView(id: EntityId, tree: EntityTree): StatementView<ExpressionStatementData>(id, tree) {
    val expr get() = tree.view<ExpressionView<*>>(data.expr)
}
