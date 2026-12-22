package io.holzfa.bloom.parser.builtin.builtin.nodes.expressions

import io.holzfa.bloom.TextRange
import io.holzfa.bloom.parser.builtin.ExpressionData
import io.holzfa.bloom.parser.builtin.ExpressionView
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTree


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
