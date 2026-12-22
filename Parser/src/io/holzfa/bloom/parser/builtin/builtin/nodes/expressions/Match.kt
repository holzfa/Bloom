package io.holzfa.bloom.parser.builtin.builtin.nodes.expressions

import io.holzfa.bloom.TextRange
import io.holzfa.bloom.parser.builtin.ExpressionData
import io.holzfa.bloom.parser.builtin.ExpressionView
import io.holzfa.bloom.parser.builtin.builtin.nodes.BlockView
import io.holzfa.bloom.parser.builtin.builtin.nodes.MatchMemberView
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityList
import io.holzfa.bloom.entityTree.EntityTree


data class MatchData(
    val target: EntityId?,
    val members: EntityList,
    val default: EntityId?,
    override val pos: TextRange
): ExpressionData {
    override fun view(id: EntityId, tree: EntityTree) = MatchView(id, tree)
}
class MatchView(id: EntityId, tree: EntityTree): ExpressionView<MatchData>(id, tree) {
    val target get() = data.target?.let { tree.view<ExpressionView<*>>(it) }
    val members get() = data.members.map { tree.view<MatchMemberView>(it) }
    val default get() = data.default?.let { tree.view<BlockView>(it) }
}
