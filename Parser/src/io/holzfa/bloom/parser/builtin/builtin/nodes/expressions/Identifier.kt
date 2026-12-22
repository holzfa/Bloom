package io.holzfa.bloom.parser.builtin.builtin.nodes.expressions

import io.holzfa.bloom.TextRange
import io.holzfa.bloom.parser.builtin.ExpressionData
import io.holzfa.bloom.parser.builtin.ExpressionView
import io.holzfa.bloom.parser.builtin.builtin.nodes.Identifier
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTree

data class IdentifierData(
    val identifier: Identifier,
    override val pos: TextRange
): ExpressionData {
    override fun view(id: EntityId, tree: EntityTree) = IdentifierView(id, tree)
}
class IdentifierView(id: EntityId, tree: EntityTree): ExpressionView<IdentifierData>(id, tree) {
    val identifier get() = data.identifier
}
