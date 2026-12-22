package io.holzfa.bloom.parser.builtin.builtin.nodes.declarations

import io.holzfa.bloom.TextRange
import io.holzfa.bloom.parser.builtin.AstData
import io.holzfa.bloom.parser.builtin.AstView
import io.holzfa.bloom.parser.builtin.ExpressionView
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityList
import io.holzfa.bloom.entityTree.EntityTree


data class EnumMemberData(
    val name: String,
    val values: EntityList?,
    val initializer: EntityId?,
    override val pos: TextRange
): AstData {
    override fun view(id: EntityId, tree: EntityTree) = EnumMemberView(id, tree)
}
class EnumMemberView(id: EntityId, tree: EntityTree): AstView<EnumMemberData>(id, tree) {
    val name get() = data.name
    val values get() = data.values?.map { tree.view<ExpressionView<*>>(it) }
    val initializer get() = data.initializer?.let { tree.view<ExpressionView<*>>(it) }
}
