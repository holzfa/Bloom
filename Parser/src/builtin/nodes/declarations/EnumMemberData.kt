package builtin.nodes.declarations

import builtin.nodes.AstView
import TextRange
import builtin.nodes.AstData
import builtin.nodes.ExpressionData
import builtin.nodes.Identifier
import entityTree.EntityId
import entityTree.EntityList
import entityTree.EntityTree

data class EnumMemberData(
    val name: Identifier,
    val values: EntityList?,
    val initializer: EntityId?,
    override val pos: TextRange
): AstData
class EnumMemberView(override val id: EntityId, override val tree: EntityTree): AstView<EnumMemberData> {
    val name get() = data.name
    val values get() = data.values?.map { tree[it] as ExpressionData }
    val initializer get() = data.initializer?.let { tree[it] as ExpressionData }
}