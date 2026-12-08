package builtin.nodes.declarations

import builtin.nodes.DeclarationView
import TextRange
import builtin.nodes.ImplementationData
import builtin.nodes.Modifier
import builtin.nodes.ParameterData
import entityTree.EntityId
import entityTree.EntityList
import entityTree.EntityTree
import kotlin.let

data class EnumData(
    val modifiers: Set<Modifier>,
    val name: String,
    val parameters: EntityList?,
    val base: EntityId?,
    val members: EntityList?,
    override val declarations: EntityList?,
    override val pos: TextRange
): InstanceData
class EnumView(override val id: EntityId, override val tree: EntityTree): InstanceView<EnumData> {
    val modifiers get() = data.modifiers
    val name get() = data.name
    val parameters get() = data.parameters?.map { tree[it] as ParameterData }
    val base get() = data.base?.let { tree[it] as ImplementationData }
    val members get() = data.members?.map { tree[id] as EnumMemberData }
}