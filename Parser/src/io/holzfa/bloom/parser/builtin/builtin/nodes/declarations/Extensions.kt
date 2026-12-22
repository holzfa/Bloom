package io.holzfa.bloom.parser.builtin.builtin.nodes.declarations

import io.holzfa.bloom.TextRange
import io.holzfa.bloom.parser.builtin.DeclarationData
import io.holzfa.bloom.parser.builtin.DeclarationView
import io.holzfa.bloom.parser.builtin.TypeView
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityList
import io.holzfa.bloom.entityTree.EntityTree


data class ExtensionsData(
    val targetType: EntityId,
    val declarations: EntityList?,
    override val pos: TextRange
): DeclarationData {
    override fun view(id: EntityId, tree: EntityTree) = ExtensionsView(id, tree)
}
class ExtensionsView(id: EntityId, tree: EntityTree): DeclarationView<ExtensionsData>(id, tree) {
    val targetType get() = tree.view<TypeView<*>>(data.targetType)
    val declarations get() = data.declarations?.map { tree.view<DeclarationView<*>>(it) }
}
