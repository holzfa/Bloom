package builtin.nodes.statements

import io.holzfa.bloom.TextRange
import StatementData
import StatementView
import ExpressionView
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTree


data class ReturnData(
    val value: EntityId?,
    override val pos: TextRange
): StatementData {
    override fun view(id: EntityId, tree: EntityTree) = ReturnView(id, tree)
}
class ReturnView(id: EntityId, tree: EntityTree): StatementView<ReturnData>(id, tree) {
    val value get() = data.value?.let { tree.view<ExpressionView<*>>(it) }
}
