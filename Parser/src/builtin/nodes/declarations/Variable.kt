package builtin.nodes.declarations

import TextRange
import builtin.nodes.DeclarationData
import builtin.nodes.DeclarationView
import builtin.nodes.ExpressionView
import builtin.nodes.GenericData
import builtin.nodes.Identifier
import builtin.nodes.ImplementationData
import builtin.nodes.Modifier
import builtin.nodes.ParameterData
import builtin.nodes.TypeView
import builtin.nodes.VariableModifier
import entityTree.EntityId
import entityTree.EntityTree
import entityTree.view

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
