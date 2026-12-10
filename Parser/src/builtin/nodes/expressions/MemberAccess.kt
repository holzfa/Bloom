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


data class MemberAccessData(
    val parent: EntityId,
    val child: EntityId?,
    override val pos: TextRange
): ExpressionData {
    override fun view(id: EntityId, tree: EntityTree) = MemberAccessView(id, tree)
}
class MemberAccessView(id: EntityId, tree: EntityTree): ExpressionView<MemberAccessData>(id, tree) {
    val parent get() = tree.view<ExpressionView<*>>(data.parent)
    val child get() = data.child?.let { tree.view<ExpressionView<*>>(it) }
}
