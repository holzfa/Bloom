package builtin.nodes.expressions

import builtin.nodes.ExpressionView
import TextRange
import builtin.nodes.ExpressionData
import builtin.nodes.Identifier
import entityTree.EntityId
import entityTree.EntityTree

data class IdentifierData(
    val identifier: Identifier,
    override val pos: TextRange
): ExpressionData {
    override fun view(id: EntityId, tree: EntityTree) = IdentifierView(id, tree)
}
class IdentifierView(id: EntityId, tree: EntityTree): ExpressionView<IdentifierData>(id, tree) {
    val identifier get() = data.identifier
}
