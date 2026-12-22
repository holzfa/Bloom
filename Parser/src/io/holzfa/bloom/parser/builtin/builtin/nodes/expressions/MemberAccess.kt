package io.holzfa.bloom.parser.builtin.builtin.nodes.expressions

import io.holzfa.bloom.TextRange
import io.holzfa.bloom.parser.builtin.ExpressionData
import io.holzfa.bloom.parser.builtin.ExpressionView
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTree


data class MemberAccessData(
    val parent: EntityId,
    val child: EntityId?,
    override val pos: TextRange
): ExpressionData {
    override fun view(id: EntityId, tree: EntityTree) = MemberAccessView(id, tree)
}
class MemberAccessView(id: EntityId, tree: EntityTree): ExpressionView<MemberAccessData>(id, tree) {
    val parent get() = tree.view<ExpressionView<*>>(data.parent)
    val child get() = data.child?.let { tree.view<ExpressionView<*>>(it) }
}
