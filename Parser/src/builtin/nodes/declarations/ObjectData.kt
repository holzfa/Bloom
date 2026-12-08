package builtin.nodes.declarations

import TextRange
import builtin.nodes.GenericData
import builtin.nodes.ImplementationData
import builtin.nodes.Modifier
import builtin.nodes.ParameterData
import entityTree.EntityId
import entityTree.EntityList
import entityTree.EntityTree

data class ObjectData(
    val modifiers: Set<Modifier>,
    val name: String,
    val bases: EntityList?,
    override val declarations: EntityList?,
    override val pos: TextRange
): InstanceData
class ObjectView(override val id: EntityId, override val tree: EntityTree): InstanceView<ObjectData> {
    val modifiers get() = data.modifiers
    val name get() = data.name
    val bases get() = data.bases?.map { tree[it] as ImplementationData }
}