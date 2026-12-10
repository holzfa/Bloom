package builtin.nodes.declarations

import TextRange
import AstData
import AstView
import DeclarationData
import DeclarationView
import StatementData
import StatementView
import ExpressionData
import ExpressionView
import builtin.nodes.Identifier
import builtin.nodes.Modifier
import TypeView
import builtin.nodes.VariableModifier
import entityTree.EntityId
import entityTree.EntityTree


data class VariableData(
    val modifiers: Set<Modifier>,
    val kind: VariableModifier,
    val name: Identifier,
    val type: EntityId?,
    val initializer: EntityId?,
    override val pos: TextRange
): DeclarationData {
    override fun view(id: EntityId, tree: EntityTree) = VariableView(id, tree)
}
class VariableView(id: EntityId, tree: EntityTree): DeclarationView<VariableData>(id, tree) {
    val modifiers get() = data.modifiers
    val kind get() = data.kind
    val name get() = data.name
    val type get() = data.type?.let { tree.view<TypeView<*>>(it) }
    val initializer get() = data.initializer?.let { tree.view<ExpressionView<*>>(it) }
}
