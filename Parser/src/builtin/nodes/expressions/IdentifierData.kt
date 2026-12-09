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
): ExpressionData
class IdentifierView(override val id: EntityId, override val tree: EntityTree): ExpressionView<IdentifierData> {
    val identifier get() = data.identifier
}
