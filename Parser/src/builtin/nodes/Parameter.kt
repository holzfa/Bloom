package builtin.nodes


import io.holzfa.bloom.TextRange
import AstData
import AstView
import TypeView
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTree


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
