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
import entityTree.EntityId
import entityTree.EntityTree


data class WhileData(
    val condition: EntityId?,
    val body: EntityId?,
    override val pos: TextRange
): StatementData {
    override fun view(id: EntityId, tree: EntityTree) = WhileView(id, tree)
}
class WhileView(id: EntityId, tree: EntityTree): StatementView<WhileData>(id, tree) {
    val condition get() = data.condition?.let { tree.view<ExpressionView<*>>(it) }
    val body get() = data.body?.let { tree.view<BlockView>(it) }
}
