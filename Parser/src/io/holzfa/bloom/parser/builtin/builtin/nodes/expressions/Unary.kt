package io.holzfa.bloom.parser.builtin.builtin.nodes.expressions

import io.holzfa.bloom.TextRange
import io.holzfa.bloom.parser.builtin.ExpressionData
import io.holzfa.bloom.parser.builtin.ExpressionView
import io.holzfa.bloom.parser.builtin.builtin.nodes.UnaryOperator
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTree


data class UnaryData(
    val operand: EntityId,
    val operator: UnaryOperator,
    val isPostFix: Boolean,
    override val pos: TextRange
): ExpressionData {
    override fun view(id: EntityId, tree: EntityTree) = UnaryView(id, tree)
}
class UnaryView(id: EntityId, tree: EntityTree): ExpressionView<UnaryData>(id, tree) {
    val operand get() = tree.view<ExpressionView<*>>(data.operand)
    val operator get() = data.operator
    val isPostFix get() = data.isPostFix
}
