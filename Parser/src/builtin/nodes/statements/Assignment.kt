package builtin.nodes.statements

import TextRange
import AstData
import AstView
import DeclarationData
import DeclarationView
import StatementData
import StatementView
import ExpressionData
import ExpressionView
import builtin.nodes.AssignmentModifier
import entityTree.EntityId
import entityTree.EntityTree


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
