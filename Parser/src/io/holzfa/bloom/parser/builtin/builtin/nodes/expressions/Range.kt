package io.holzfa.bloom.parser.builtin.builtin.nodes.expressions

import io.holzfa.bloom.TextRange
import io.holzfa.bloom.parser.builtin.ExpressionData
import io.holzfa.bloom.parser.builtin.ExpressionView
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTree


data class RangeData(
    val from: EntityId?,
    val to: EntityId?,
    override val pos: TextRange
): ExpressionData {
    override fun view(id: EntityId, tree: EntityTree) = RangeView(id, tree)
}
class RangeView(id: EntityId, tree: EntityTree): ExpressionView<RangeData>(id, tree) {
    val from get() = data.from?.let { tree.view<ExpressionView<*>>(it) }
    val to get() = data.to?.let { tree.view<ExpressionView<*>>(it) }
}
