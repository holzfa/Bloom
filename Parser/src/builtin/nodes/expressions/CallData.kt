package builtin.nodes.expressions

import builtin.nodes.ExpressionView
import TextRange
import builtin.nodes.BlockData
import builtin.nodes.ExpressionData
import entityTree.EntityId
import entityTree.EntityList
import entityTree.EntityTree
import kotlin.let

data class CallData(
    val callee: EntityId,
    val generics: List<String>?,
    val parameters: EntityList?,
    val body: EntityId?,
    override val pos: TextRange
): ExpressionData
class CallView(override val id: EntityId, override val tree: EntityTree): ExpressionView<CallData> {
    val generics get() = data.generics
    val callee get() = data.callee.let { tree[it] as ExpressionData }
    val parameters get() = data.parameters?.map { tree[it] as ExpressionData }
    val body get() = data.body?.let { tree[it] as BlockData }
}