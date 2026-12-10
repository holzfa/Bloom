package builtin.nodes.expressions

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


data class ArrayLiteralData(
    val elements: EntityList,
    override val pos: TextRange
): ExpressionData {
    override fun view(id: EntityId, tree: EntityTree) = ArrayLiteralView(id, tree)
}
class ArrayLiteralView(id: EntityId, tree: EntityTree): ExpressionView<ArrayLiteralData>(id, tree) {
    val elements get() = data.elements.map { tree.view<ExpressionView<*>>(it) }
}
