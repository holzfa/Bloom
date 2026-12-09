package builtin.nodes.expressions

import builtin.nodes.ExpressionView
import TextRange
import builtin.nodes.ExpressionData
import builtin.nodes.declarations.InstanceView
import entityTree.EntityId
import entityTree.EntityList
import entityTree.EntityTree

data class ArrayLiteralData(
    val elements: EntityList,
    override val pos: TextRange
): ExpressionData
class StructView(override val id: EntityId, override val tree: EntityTree): ExpressionView<ArrayLiteralData> {
    val elements get() = data.elements.map { tree[it] as ExpressionData }
}
