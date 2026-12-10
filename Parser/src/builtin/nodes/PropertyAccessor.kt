package builtin.nodes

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
import entityTree.EntityTree


data class PropertyAccessorData(
    val body: EntityId?,
    override val pos: TextRange
): AstData {
    override fun view(id: EntityId, tree: EntityTree) = PropertyAccessorView(id, tree)
}
class PropertyAccessorView(id: EntityId, tree: EntityTree): AstView<PropertyAccessorData>(id, tree) {
    val body get() = data.body?.let { tree.view<BlockView>(it) }
}
