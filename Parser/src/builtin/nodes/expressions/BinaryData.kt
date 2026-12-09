package builtin.nodes.expressions

import TextRange
import builtin.nodes.BinaryOperator
import builtin.nodes.ExpressionData
import builtin.nodes.ExpressionView
import entityTree.EntityId
import entityTree.EntityTree

data class BinaryData(
    val left: EntityId,
    val operator: BinaryOperator,
    val right: EntityId?,
    override val pos: TextRange
): ExpressionData
class BinaryView(override val id: EntityId, override val tree: EntityTree): ExpressionView<BinaryData> {
    val operator get() = data.operator
    val left get() = data.left.let { tree[it] as ExpressionData }
    val right get() = data.right?.let { tree[it] as ExpressionData }
}
