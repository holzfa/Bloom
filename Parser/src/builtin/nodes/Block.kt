package builtin.nodes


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
import entityTree.EntityList
import entityTree.EntityTree


data class BlockData(
    val statementIds: EntityList,
    override val pos: TextRange
): AstData {
    override fun view(id: EntityId, tree: EntityTree) = BlockView(id, tree)
}
class BlockView(id: EntityId, tree: EntityTree): AstView<BlockData>(id, tree) {
    val statements get() = data.statementIds.map { tree.view<StatementView<*>>(it) }
}
