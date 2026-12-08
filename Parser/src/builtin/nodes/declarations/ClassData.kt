package builtin.nodes.declarations

import TextRange
import builtin.nodes.*
import entityTree.EntityId
import entityTree.EntityList
import entityTree.EntityTree

data class ClassData(
    val modifiers: Set<Modifier>,
    val name: String,
    val generics: EntityList?,
    val parameters: EntityList?,
    val bases: EntityList?,
    override val declarations: EntityList?,
    override val pos: TextRange
): InstanceData
class ClassView(override val id: EntityId, override val tree: EntityTree): InstanceView<ClassData> {
    val modifiers get() = data.modifiers
    val name get() = data.name
    val generics get() = data.generics?.map { tree[it] as GenericData }
    val parameters get() = data.parameters?.map { tree[it] as ParameterData }
    val bases get() = data.bases?.map { tree[it] as ImplementationData }
}
