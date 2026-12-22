package builtin.nodes.expressions

import io.holzfa.bloom.TextRange
import ExpressionData
import ExpressionView
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityList
import io.holzfa.bloom.entityTree.EntityTree


data class ArrayLiteralData(
    val elements: EntityList,
    override val pos: TextRange
): ExpressionData {
    override fun view(id: EntityId, tree: EntityTree) = ArrayLiteralView(id, tree)
}
class ArrayLiteralView(id: EntityId, tree: EntityTree): ExpressionView<ArrayLiteralData>(id, tree) {
    val elements get() = data.elements.map { tree.view<ExpressionView<*>>(it) }
}
