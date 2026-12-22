package io.holzfa.bloom.parser.builtin.builtin.nodes

import io.holzfa.bloom.TextRange
import io.holzfa.bloom.parser.builtin.ExpressionData
import io.holzfa.bloom.parser.builtin.ExpressionView
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTree


data class MatchMemberData(
    val pattern: EntityId?,
    val body: EntityId?,
    override val pos: TextRange
): ExpressionData {
    override fun view(id: EntityId, tree: EntityTree) = MatchMemberView(id, tree)
}
class MatchMemberView(id: EntityId, tree: EntityTree): ExpressionView<MatchMemberData>(id, tree) {
    val pattern get() = data.pattern?.let { tree.view<ExpressionView<*>>(it) }
    val body get() = data.body?.let { tree.view<BlockView>(it) }
}
