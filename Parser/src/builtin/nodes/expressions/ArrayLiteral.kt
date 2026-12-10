package builtin.nodes.expressions

import builtin.nodes.ExpressionView
import TextRange
import builtin.nodes.ExpressionData
import entityTree.EntityId
import entityTree.EntityList
import entityTree.EntityTree
import entityTree.view

data class ArrayLiteralData(
    val elements: EntityList,
    override val pos: TextRange
): ExpressionData {
    override fun view(id: EntityId, tree: EntityTree) = ArrayLiteralView(id, tree)
}
class ArrayLiteralView(id: EntityId, tree: EntityTree): ExpressionView<ArrayLiteralData>(id, tree) {
    val elements get() = data.elements.map { tree.view<ExpressionView<*>>(it) }
}
