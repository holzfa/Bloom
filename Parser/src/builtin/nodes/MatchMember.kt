package builtin.nodes

import TextRange
import entityTree.EntityId
import entityTree.EntityTree
import entityTree.view

data class MatchMemberData(
    val pattern: EntityId?,
    val body: EntityId?,
    override val pos: TextRange
): ExpressionData {
    override fun view(id: EntityId, tree: EntityTree) = MatchMemberView(id, tree)
}
class MatchMemberView(id: EntityId, tree: EntityTree): ExpressionView<MatchMemberData>(id, tree) {
    val pattern get() = data.pattern?.let { tree.view<ExpressionView<*>>(it) }
    val body get() = data.body?.let { tree.view<BlockView>(it) }
}
