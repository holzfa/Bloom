package builtin.nodes.statements

import TextRange
import AstData
import AstView
import DeclarationData
import DeclarationView
import StatementData
import StatementView
import ExpressionData
import ExpressionView
import TypeView
import builtin.nodes.Identifier
import builtin.nodes.VariableModifier
import entityTree.EntityId
import entityTree.EntityTree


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
