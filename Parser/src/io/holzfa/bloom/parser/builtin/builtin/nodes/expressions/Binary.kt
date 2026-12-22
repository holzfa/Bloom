package io.holzfa.bloom.parser.builtin.builtin.nodes.expressions

import io.holzfa.bloom.TextRange
import io.holzfa.bloom.parser.builtin.ExpressionData
import io.holzfa.bloom.parser.builtin.ExpressionView
import io.holzfa.bloom.parser.builtin.builtin.nodes.BinaryOperator
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTree


data class BinaryData(
    val left: EntityId,
    val operator: BinaryOperator,
    val right: EntityId?,
    override val pos: TextRange
): ExpressionData {
    override fun view(id: EntityId, tree: EntityTree) = BinaryView(id, tree)
}
class BinaryView(id: EntityId, tree: EntityTree): ExpressionView<BinaryData>(id, tree) {
    val operator get() = data.operator
    val left get() = tree.view<ExpressionView<*>>(data.left)
    val right get() = data.right?.let { tree.view<ExpressionView<*>>(it) }
}
