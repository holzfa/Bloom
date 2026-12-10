package builtin.nodes.declarations

import TextRange
import AstData
import AstView
import DeclarationData
import DeclarationView
import StatementData
import StatementView
import ExpressionData
import ExpressionView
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
): InstanceData {
    override fun view(id: EntityId, tree: EntityTree) = StructView(id, tree)
}
class StructView(id: EntityId, tree: EntityTree): InstanceView<StructData>(id, tree) {
    val modifiers get() = data.modifiers
    val name get() = data.name
    val generics get() = data.generics?.map { tree.view<GenericView>(it) }
    val parameters get() = data.parameters?.map { tree.view<ParameterView>(it) }
    val bases get() = data.bases?.map { tree.view<ImplementationView>(it) }
}
