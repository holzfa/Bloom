package builtin.nodes.declarations

import TextRange
import builtin.nodes.DeclarationData
import builtin.nodes.DeclarationView
import builtin.nodes.ExpressionData
import builtin.nodes.GenericData
import builtin.nodes.Identifier
import builtin.nodes.ImplementationData
import builtin.nodes.Modifier
import builtin.nodes.ParameterData
import builtin.nodes.TypeData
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
): DeclarationData
class VariableView(override val id: EntityId, override val tree: EntityTree): DeclarationView<VariableData> {
    val modifiers get() = data.modifiers
    val kind get() = data.kind
    val name get() = data.name
    val type get() = data.type?.let { tree[it] as TypeData }
    val initializer get() = data.initializer?.let { tree[it] as ExpressionData }
}
