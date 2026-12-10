package builtin.nodes.types

import TextRange
import AstData
import AstView
import DeclarationData
import DeclarationView
import StatementData
import StatementView
import ExpressionData
import ExpressionView
import TypeView
import builtin.nodes.Identifier
import TypeData
import entityTree.EntityId
import entityTree.EntityList
import entityTree.EntityTree


data class GenericTypeData(
    val name: Identifier,
    val genericTypes: EntityList,
    override val isNullable: Boolean,
    override val pos: TextRange
): TypeData {
    override fun view(id: EntityId, tree: EntityTree) = GenericTypeView(id, tree)
}
class GenericTypeView(id: EntityId, tree: EntityTree): TypeView<GenericTypeData>(id, tree) {
    val name get() = data.name
    val genericTypes get() = data.genericTypes.map { tree.view<TypeView<*>>(it) }
    val isNullable get() = data.isNullable
}
