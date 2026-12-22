package io.holzfa.bloom.parser.builtin.builtin.nodes


import io.holzfa.bloom.TextRange
import io.holzfa.bloom.parser.builtin.AstData
import io.holzfa.bloom.parser.builtin.AstView
import io.holzfa.bloom.parser.builtin.StatementView
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityList
import io.holzfa.bloom.entityTree.EntityTree


data class BlockData(
    val statementIds: EntityList,
    override val pos: TextRange
): AstData {
    override fun view(id: EntityId, tree: EntityTree) = BlockView(id, tree)
}
class BlockView(id: EntityId, tree: EntityTree): AstView<BlockData>(id, tree) {
    val statements get() = data.statementIds.map { tree.view<StatementView<*>>(it) }
}
