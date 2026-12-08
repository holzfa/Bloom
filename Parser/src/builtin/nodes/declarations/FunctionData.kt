package builtin.nodes.declarations

import TextRange
import builtin.nodes.*
import entityTree.EntityId
import entityTree.EntityList
import entityTree.EntityTree

data class FunctionData(
    val modifiers: Set<Modifier>,
    val name: EntityId?,
    val generics: EntityList?,
    val parameters: EntityList?,
    val returnType: EntityId?,
    val body: EntityId?,
    override val pos: TextRange
): DeclarationData
class FunctionView(override val id: EntityId, override val tree: EntityTree): DeclarationView<FunctionData> {
    val modifiers get() = data.modifiers
    val name get() = data.name?.let { tree[it] as ComplexNameData }
    val generics get() = data.generics?.map { tree[it] as GenericData }
    val parameters get() = data.parameters?.map { tree[it] as ParameterData }
    val returnType get() = data.returnType?.let { tree[it] as TypeData }
    val body get() = data.body?.let { tree[it] as BlockData }
}
