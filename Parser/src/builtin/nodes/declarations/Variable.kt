package builtin.nodes.declarations

import TextRange
import DeclarationData
import DeclarationView
import ExpressionView
import builtin.nodes.Identifier
import builtin.nodes.Modifier
import TypeView
import builtin.nodes.VariableModifier
import entityTree.EntityId
import entityTree.EntityTree


data class VariableDeclarationData(
    val modifiers: Set<Modifier>,
    val kind: VariableModifier,
    val name: String,
    val type: EntityId?,
    val initializer: EntityId?,
    override val pos: TextRange
): DeclarationData {
    override fun view(id: EntityId, tree: EntityTree) = VariableDeclarationView(id, tree)
}
class VariableDeclarationView(id: EntityId, tree: EntityTree): DeclarationView<VariableDeclarationData>(id, tree) {
    val modifiers get() = data.modifiers
    val kind get() = data.kind
    val name get() = data.name
    val type get() = data.type?.let { tree.view<TypeView<*>>(it) }
    val initializer get() = data.initializer?.let { tree.view<ExpressionView<*>>(it) }
}
