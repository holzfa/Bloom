package builtin.nodes.declarations

import TextRange
import builtin.nodes.BlockView
import builtin.nodes.DeclarationData
import builtin.nodes.DeclarationView
import builtin.nodes.Modifier
import builtin.nodes.ParameterView
import entityTree.EntityId
import entityTree.EntityList
import entityTree.EntityTree
import entityTree.view

data class ConstructorData(
    val modifiers: Set<Modifier>,
    val parameters: EntityList?,
    val body: EntityId?,
    override val pos: TextRange
): DeclarationData {
    override fun view(id: EntityId, tree: EntityTree) = ConstructorView(id, tree)
}
class ConstructorView(id: EntityId, tree: EntityTree): DeclarationView<ConstructorData>(id, tree) {
    val modifiers get() = data.modifiers
    val parameters get() = data.parameters?.map { tree.view<ParameterView>(it) }
    val body get() = data.body?.let { tree.view<BlockView>(it) }
}
