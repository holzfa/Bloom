package builtin.nodes

import TextRange
import entityTree.EntityId
import entityTree.EntityTree

data class ParameterData(
    val modifiers: Set<Modifier>,
    val kind: VariableModifier?,
    val name: Identifier,
    val type: EntityId,
    override val pos: TextRange
): AstData
class ParameterView(override val id: EntityId, override val tree: EntityTree): AstView<ParameterData> {
    val modifiers get() = data.modifiers
    val name get() = data.name
    val kind get() = data.kind
    val type get() = tree[data.type] as? TypeData
}