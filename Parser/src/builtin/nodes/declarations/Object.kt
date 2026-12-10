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
import builtin.nodes.GenericData
import builtin.nodes.ImplementationView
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
): InstanceData {
    override fun view(id: EntityId, tree: EntityTree) = ObjectView(id, tree)
}
class ObjectView(id: EntityId, tree: EntityTree): InstanceView<ObjectData>(id, tree) {
    val modifiers get() = data.modifiers
    val name get() = data.name
    val bases get() = data.bases?.map { tree.view<ImplementationView>(it) }
}
