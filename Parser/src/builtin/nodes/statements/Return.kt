package builtin.nodes.statements

import builtin.nodes.ExpressionView
import builtin.nodes.StatementData
import builtin.nodes.StatementView
import TextRange
import entityTree.EntityId
import entityTree.EntityTree
import entityTree.view

data class ReturnData(
    val value: EntityId?,
    override val pos: TextRange
): StatementData {
    override fun view(id: EntityId, tree: EntityTree) = ReturnView(id, tree)
}
class ReturnView(id: EntityId, tree: EntityTree): StatementView<ReturnData>(id, tree) {
    val value get() = data.value?.let { tree.view<ExpressionView<*>>(it) }
}
