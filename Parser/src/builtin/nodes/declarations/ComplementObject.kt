package builtin.nodes.declarations

import TextRange
import builtin.nodes.DeclarationData
import builtin.nodes.DeclarationView
import entityTree.EntityId
import entityTree.EntityList
import entityTree.EntityTree
import entityTree.view

data class ComplementObjectData(
    override val declarations: EntityList?,
    override val pos: TextRange
): InstanceData {
    override fun view(id: EntityId, tree: EntityTree) = ComplementObjectView(id, tree)
}
class ComplementObjectView(id: EntityId, tree: EntityTree): InstanceView<ComplementObjectData>(id, tree)