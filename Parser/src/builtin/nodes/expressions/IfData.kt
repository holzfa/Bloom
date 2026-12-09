package builtin.nodes.expressions

import builtin.nodes.ExpressionView
import TextRange
import builtin.nodes.ExpressionData
import entityTree.EntityId
import entityTree.EntityTree

data class IfData(
    val condition: EntityId?,
    val thenBranch: EntityId?,
    val elseBranch: EntityId?,
    override val pos: TextRange
): ExpressionData
class IfView(override val id: EntityId, override val tree: EntityTree): ExpressionView<IfData> {
    val condition get() = data.condition?.let { tree[it] as ExpressionData }
    val thenBranch get() = data.thenBranch?.let { tree[it] as ExpressionData }
    val elseBranch get() = data.elseBranch?.let { tree[it] as ExpressionData }
}
