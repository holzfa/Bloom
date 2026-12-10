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
import builtin.nodes.ImplementationView
import builtin.nodes.Modifier
import builtin.nodes.ParameterView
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
): InstanceData {
    override fun view(id: EntityId, tree: EntityTree) = EnumView(id, tree)
}
class EnumView(id: EntityId, tree: EntityTree): InstanceView<EnumData>(id, tree) {
    val modifiers get() = data.modifiers
    val name get() = data.name
    val parameters get() = data.parameters?.map { tree.view<ParameterView>(it) }
    val base get() = data.base?.let { tree.view<ImplementationView>(it) }
    val members get() = data.members?.map { tree.view<EnumMemberView>(it) }
}
