package builtin.nodes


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
import entityTree.EntityId
import entityTree.EntityTree


data class ParameterData(
    val modifiers: Set<Modifier>,
    val kind: VariableModifier?,
    val name: Identifier,
    val type: EntityId,
    override val pos: TextRange
): AstData {
    override fun view(id: EntityId, tree: EntityTree) = ParameterView(id, tree)
}
class ParameterView(id: EntityId, tree: EntityTree): AstView<ParameterData>(id, tree) {
    val modifiers get() = data.modifiers
    val name get() = data.name
    val kind get() = data.kind
    val type get() = tree.view<TypeView<*>>(data.type)
}
