package io.holzfa.bloom.parser.builtin.builtin.nodes.expressions

import io.holzfa.bloom.TextRange
import io.holzfa.bloom.parser.builtin.ExpressionData
import io.holzfa.bloom.parser.builtin.ExpressionView
import io.holzfa.bloom.parser.builtin.builtin.nodes.LiteralType
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTree

data class LiteralData(
    val type: LiteralType,
    val textRepresentation: String,
    override val pos: TextRange
): ExpressionData {
    override fun view(id: EntityId, tree: EntityTree) = LiteralView(id, tree)
}
class LiteralView(id: EntityId, tree: EntityTree): ExpressionView<LiteralData>(id, tree) {
    val type get() = data.type
    val textRepresentation get() = data.textRepresentation
}
