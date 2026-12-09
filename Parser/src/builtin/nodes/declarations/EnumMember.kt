package builtin.nodes.declarations

import builtin.nodes.AstView
import TextRange
import builtin.nodes.AstData
import builtin.nodes.ExpressionView
import builtin.nodes.Identifier
import entityTree.EntityId
import entityTree.EntityList
import entityTree.EntityTree
import entityTree.view

data class EnumMemberData(
    val name: Identifier,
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
