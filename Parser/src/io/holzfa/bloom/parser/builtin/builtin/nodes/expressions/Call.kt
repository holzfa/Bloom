package io.holzfa.bloom.parser.builtin.builtin.nodes.expressions

import io.holzfa.bloom.TextRange
import io.holzfa.bloom.parser.builtin.ExpressionData
import io.holzfa.bloom.parser.builtin.ExpressionView
import io.holzfa.bloom.parser.builtin.builtin.nodes.BlockView
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityList
import io.holzfa.bloom.entityTree.EntityTree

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
