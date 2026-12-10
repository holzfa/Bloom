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
import builtin.nodes.BlockView
import builtin.nodes.MatchMemberView
import entityTree.EntityId
import entityTree.EntityList
import entityTree.EntityTree


data class MatchData(
    val target: EntityId?,
    val members: EntityList,
    val default: EntityId?,
    override val pos: TextRange
): ExpressionData {
    override fun view(id: EntityId, tree: EntityTree) = MatchView(id, tree)
}
class MatchView(id: EntityId, tree: EntityTree): ExpressionView<MatchData>(id, tree) {
    val target get() = data.target?.let { tree.view<ExpressionView<*>>(it) }
    val members get() = data.members.map { tree.view<MatchMemberView>(it) }
    val default get() = data.default?.let { tree.view<BlockView>(it) }
}
