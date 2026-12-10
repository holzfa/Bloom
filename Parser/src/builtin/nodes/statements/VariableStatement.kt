package builtin.nodes.statements

import builtin.nodes.ExpressionView
import builtin.nodes.StatementData
import builtin.nodes.StatementView
import TextRange
import builtin.nodes.TypeView
import builtin.nodes.Identifier
import builtin.nodes.VariableModifier
import entityTree.EntityId
import entityTree.EntityTree
import entityTree.view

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
