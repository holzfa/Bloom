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
import entityTree.EntityTree

data class ScalarTypeData(
    val name: Identifier,
    override val isNullable: Boolean,
    override val pos: TextRange
): TypeData {
    override fun view(id: EntityId, tree: EntityTree) = ScalarTypeView(id, tree)
}
class ScalarTypeView(id: EntityId, tree: EntityTree): TypeView<ScalarTypeData>(id, tree) {
    val name get() = data.name
    val isNullable get() = data.isNullable
}
