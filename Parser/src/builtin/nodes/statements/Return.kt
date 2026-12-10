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


data class ReturnData(
    val value: EntityId?,
    override val pos: TextRange
): StatementData {
    override fun view(id: EntityId, tree: EntityTree) = ReturnView(id, tree)
}
class ReturnView(id: EntityId, tree: EntityTree): StatementView<ReturnData>(id, tree) {
    val value get() = data.value?.let { tree.view<ExpressionView<*>>(it) }
}
