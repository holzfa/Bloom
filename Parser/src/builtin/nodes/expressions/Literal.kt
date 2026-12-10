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
import builtin.nodes.LiteralType
import entityTree.EntityId
import entityTree.EntityTree

data class LiteralData(
    val type: LiteralType,
    val textRepresentation: String,
    override val pos: TextRange
): ExpressionData {
    override fun view(id: EntityId, tree: EntityTree) = LiteralView(id, tree)
}
class LiteralView(id: EntityId, tree: EntityTree): ExpressionView<LiteralData>(id, tree) {
    val type get() = data.type
    val textRepresentation get() = data.textRepresentation
}
