package io.holzfa.bloom.parser.builtin.builtin.nodes.expressions

import io.holzfa.bloom.TextRange
import io.holzfa.bloom.parser.builtin.ExpressionData
import io.holzfa.bloom.parser.builtin.ExpressionView
import io.holzfa.bloom.parser.builtin.builtin.nodes.BlockView
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTree


data class IfData(
    val condition: EntityId?,
    val thenBranch: EntityId?,
    val elseBranch: EntityId?,
    override val pos: TextRange
): ExpressionData {
    override fun view(id: EntityId, tree: EntityTree) = IfView(id, tree)
}
class IfView(id: EntityId, tree: EntityTree): ExpressionView<IfData>(id, tree) {
    val condition get() = data.condition?.let { tree.view<ExpressionView<*>>(it) }
    val thenBranch get() = data.thenBranch?.let { tree.view<BlockView>(it) }
    val elseBranch get() = data.elseBranch?.let { tree.view<BlockView>(it) }
}
