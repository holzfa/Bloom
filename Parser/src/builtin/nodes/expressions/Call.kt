package builtin.nodes.expressions

import builtin.nodes.ExpressionView
import TextRange
import builtin.nodes.BlockView
import builtin.nodes.ExpressionData
import entityTree.EntityId
import entityTree.EntityList
import entityTree.EntityTree
import entityTree.view
import kotlin.let

data class CallData(
    val callee: EntityId,
    val generics: List<String>?,
    val parameters: EntityList?,
    val body: EntityId?,
    override val pos: TextRange
): ExpressionData {
    override fun view(id: EntityId, tree: EntityTree) = CallView(id, tree)
}
class CallView(id: EntityId, tree: EntityTree): ExpressionView<CallData>(id, tree) {
    val generics get() = data.generics
    val callee get() = data.callee.let { tree.view<ExpressionView<*>>(it) }
    val parameters get() = data.parameters?.map { tree.view<ExpressionView<*>>(it) }
    val body get() = data.body?.let { tree.view<BlockView>(it) }
}
