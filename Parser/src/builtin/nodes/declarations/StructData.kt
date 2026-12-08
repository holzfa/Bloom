package builtin.nodes.declarations

import builtin.nodes.DeclarationView
import TextRange
import builtin.nodes.*
import entityTree.EntityId
import entityTree.EntityList
import entityTree.EntityTree

data class StructData(
    val modifiers: Set<Modifier>,
    val name: String,
    val generics: EntityList?,
    val parameters: EntityList?,
    val bases: EntityList?,
    override val declarations: EntityList?,
    override val pos: TextRange
): InstanceData
class StructView(override val id: EntityId, override val tree: EntityTree): InstanceView<StructData> {
    val modifiers get() = data.modifiers
    val name get() = data.name
    val generics get() = data.generics?.map { tree[it] as GenericData }
    val parameters get() = data.parameters?.map { tree[it] as ParameterData }
    val bases get() = data.bases?.map { tree[it] as ImplementationData }
}
