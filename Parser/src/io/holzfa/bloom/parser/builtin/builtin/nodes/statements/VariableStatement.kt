package io.holzfa.bloom.parser.builtin.builtin.nodes.statements

import io.holzfa.bloom.TextRange
import io.holzfa.bloom.parser.builtin.StatementData
import io.holzfa.bloom.parser.builtin.StatementView
import io.holzfa.bloom.parser.builtin.ExpressionView
import io.holzfa.bloom.parser.builtin.TypeView
import io.holzfa.bloom.parser.builtin.builtin.nodes.Identifier
import io.holzfa.bloom.parser.builtin.builtin.nodes.VariableModifier
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTree


data class VariableStatementData(
    val mod: VariableModifier,
    val name: Identifier,
    val type: EntityId?,
    val initialValue: EntityId?,
    override val pos: TextRange
): StatementData {
    override fun view(id: EntityId, tree: EntityTree) = VariableStatementView(id, tree)
}
class VariableStatementView(id: EntityId, tree: EntityTree): StatementView<VariableStatementData>(id, tree) {
    val mod get() = data.mod
    val name get() = data.name
    val type get() = data.type?.let { tree.view<TypeView<*>>(it) }
    val initialValue get() = data.initialValue?.let { tree.view<ExpressionView<*>>(it) }
}
