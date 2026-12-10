package builtin.nodes.statements

import builtin.nodes.BlockView
import builtin.nodes.ExpressionView
import builtin.nodes.StatementData
import builtin.nodes.StatementView
import TextRange
import builtin.nodes.Identifier
import entityTree.EntityId
import entityTree.EntityTree
import entityTree.view

data class ForData(
    val itemName: Identifier?,
    val collection: EntityId?,
    val body: EntityId?,
    override val pos: TextRange
): StatementData {
    override fun view(id: EntityId, tree: EntityTree) = ForView(id, tree)
}
class ForView(id: EntityId, tree: EntityTree): StatementView<ForData>(id, tree) {
    val itemName get() = data.itemName
    val collection get() = data.collection?.let { tree.view<ExpressionView<*>>(it) }
    val body get() = data.body?.let { tree.view<BlockView>(it) }
}
