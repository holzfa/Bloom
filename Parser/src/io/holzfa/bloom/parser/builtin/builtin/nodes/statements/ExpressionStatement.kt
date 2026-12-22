package io.holzfa.bloom.parser.builtin.builtin.nodes.statements

import io.holzfa.bloom.TextRange
import io.holzfa.bloom.parser.builtin.StatementData
import io.holzfa.bloom.parser.builtin.StatementView
import io.holzfa.bloom.parser.builtin.ExpressionView
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTree


data class ExpressionStatementData(
    val expr: EntityId,
    override val pos: TextRange
): StatementData {
    override fun view(id: EntityId, tree: EntityTree) = ExpressionStatementView(id, tree)
}
class ExpressionStatementView(id: EntityId, tree: EntityTree): StatementView<ExpressionStatementData>(id, tree) {
    val expr get() = tree.view<ExpressionView<*>>(data.expr)
}
