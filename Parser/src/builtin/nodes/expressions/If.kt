package builtin.nodes.expressions

import builtin.nodes.ExpressionView
import TextRange
import builtin.nodes.BlockView
import builtin.nodes.ExpressionData
import entityTree.EntityId
import entityTree.EntityTree
import entityTree.view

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
