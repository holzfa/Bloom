package io.holzfa.bloom.parser.builtin.builtin.nodes.statements

import io.holzfa.bloom.TextRange
import io.holzfa.bloom.parser.builtin.StatementData
import io.holzfa.bloom.parser.builtin.StatementView
import io.holzfa.bloom.parser.builtin.ExpressionView
import io.holzfa.bloom.parser.builtin.builtin.nodes.AssignmentModifier
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTree


data class AssignmentData(
    val location: EntityId?,
    val mod: AssignmentModifier,
    val value: EntityId?,
    override val pos: TextRange
): StatementData {
    override fun view(id: EntityId, tree: EntityTree) = AssignmentView(id, tree)
}
class AssignmentView(id: EntityId, tree: EntityTree): StatementView<AssignmentData>(id, tree) {
    val location get() = data.location?.let { tree.view<ExpressionView<*>>(it) }
    val mod get() = data.mod
    val value get() = data.value?.let { tree.view<ExpressionView<*>>(it) }
}
