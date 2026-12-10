package builtin.nodes.statements

import builtin.nodes.ExpressionView
import builtin.nodes.StatementData
import builtin.nodes.StatementView
import TextRange
import builtin.nodes.AssignmentModifier
import entityTree.EntityId
import entityTree.EntityTree
import entityTree.view

data class AssignmentData(
    val location: EntityId?,
    val mod: AssignmentModifier,
    val value: EntityId?,
    override val pos: TextRange
): StatementData {
    override fun view(id: EntityId, tree: EntityTree) = AssignmentView(id, tree)
}
class AssignmentView(id: EntityId, tree: EntityTree): StatementView<AssignmentData>(id, tree) {
    val location get() = data.location?.let { tree.view<ExpressionView<*>>(it) }
    val mod get() = data.mod
    val value get() = data.value?.let { tree.view<ExpressionView<*>>(it) }
}
