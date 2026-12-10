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

data class ComplementObjectData(
    override val declarations: EntityList?,
    override val pos: TextRange
): InstanceData {
    override fun view(id: EntityId, tree: EntityTree) = ComplementObjectView(id, tree)
}
class ComplementObjectView(id: EntityId, tree: EntityTree): InstanceView<ComplementObjectData>(id, tree)