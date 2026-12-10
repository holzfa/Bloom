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
import entityTree.EntityId
import entityTree.EntityTree


data class IndexData(
    val callee: EntityId,
    val index: EntityId,
    override val pos: TextRange
): ExpressionData {
    override fun view(id: EntityId, tree: EntityTree) = IndexView(id, tree)
}
class IndexView(id: EntityId, tree: EntityTree): ExpressionView<IndexData>(id, tree) {
    val callee get() = tree.view<ExpressionView<*>>(data.callee)
    val index get() = tree.view<ExpressionView<*>>(data.index)
}
