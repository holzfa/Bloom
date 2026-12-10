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
import entityTree.EntityId
import entityTree.EntityList
import entityTree.EntityTree


data class EnumMemberData(
    val name: String,
    val values: EntityList?,
    val initializer: EntityId?,
    override val pos: TextRange
): AstData {
    override fun view(id: EntityId, tree: EntityTree) = EnumMemberView(id, tree)
}
class EnumMemberView(id: EntityId, tree: EntityTree): AstView<EnumMemberData>(id, tree) {
    val name get() = data.name
    val values get() = data.values?.map { tree.view<ExpressionView<*>>(it) }
    val initializer get() = data.initializer?.let { tree.view<ExpressionView<*>>(it) }
}
