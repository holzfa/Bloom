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
import TypeData
import TypeView
import entityTree.EntityId
import entityTree.EntityList
import entityTree.EntityTree


data class LambdaTypeData(
    val parameters: EntityList,
    val returnType: EntityId,
    override val isNullable: Boolean,
    override val pos: TextRange
): TypeData {
    override fun view(id: EntityId, tree: EntityTree) = LambdaTypeView(id, tree)
}
class LambdaTypeView(id: EntityId, tree: EntityTree): TypeView<LambdaTypeData>(id, tree) {
    val parameters get() = data.parameters.map { tree.view<TypeView<*>>(it) }
    val returnType get() = tree.view<TypeView<*>>(data.returnType)
    val isNullable get() = data.isNullable
}
