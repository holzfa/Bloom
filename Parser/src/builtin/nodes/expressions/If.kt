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
import builtin.nodes.BlockView
import entityTree.EntityId
import entityTree.EntityTree


data class IfData(
    val condition: EntityId?,
    val thenBranch: EntityId?,
    val elseBranch: EntityId?,
    override val pos: TextRange
): ExpressionData {
    override fun view(id: EntityId, tree: EntityTree) = IfView(id, tree)
}
class IfView(id: EntityId, tree: EntityTree): ExpressionView<IfData>(id, tree) {
    val condition get() = data.condition?.let { tree.view<ExpressionView<*>>(it) }
    val thenBranch get() = data.thenBranch?.let { tree.view<BlockView>(it) }
    val elseBranch get() = data.elseBranch?.let { tree.view<BlockView>(it) }
}
