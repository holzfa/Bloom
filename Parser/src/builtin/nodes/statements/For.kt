package builtin.nodes.statements

import builtin.nodes.BlockView
import TextRange
import AstData
import AstView
import DeclarationData
import DeclarationView
import StatementData
import StatementView
import ExpressionData
import ExpressionView
import builtin.nodes.Identifier
import entityTree.EntityId
import entityTree.EntityTree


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
