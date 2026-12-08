package builtin.nodes.declarations

import TextRange
import builtin.nodes.BlockData
import builtin.nodes.DeclarationData
import builtin.nodes.DeclarationView
import builtin.nodes.Modifier
import builtin.nodes.ParameterData
import entityTree.EntityId
import entityTree.EntityList
import entityTree.EntityTree

data class ConstructorData(
    val modifiers: Set<Modifier>,
    val parameters: EntityList?,
    val body: EntityId?,
    override val pos: TextRange
): DeclarationData
class ConstructorView(override val id: EntityId, override val tree: EntityTree): DeclarationView<ConstructorData> {
    val modifier get() = data.modifiers
    val parameters get() = data.parameters?.map { tree[it] as ParameterData }
    val body get() = data.body?.let { tree[it] as BlockData }
}