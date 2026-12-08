package builtin.nodes.declarations

import TextRange
import builtin.nodes.DeclarationData
import builtin.nodes.DeclarationView
import entityTree.EntityId
import entityTree.EntityList
import entityTree.EntityTree

data class ComplementObjectData(
    val declarations: EntityList?,
    override val pos: TextRange
): DeclarationData
class ComplementObjectView(override val id: EntityId, override val tree: EntityTree): DeclarationView<ComplementObjectData> {
    val declarations get() = data.declarations?.map { tree[it] as DeclarationData }
}