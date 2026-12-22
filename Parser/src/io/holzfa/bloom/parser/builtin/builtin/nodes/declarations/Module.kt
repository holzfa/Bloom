package io.holzfa.bloom.parser.builtin.builtin.nodes.declarations

import io.holzfa.bloom.TextRange
import io.holzfa.bloom.parser.builtin.DeclarationData
import io.holzfa.bloom.parser.builtin.DeclarationView
import io.holzfa.bloom.parser.builtin.builtin.nodes.IdentifierPath
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityList
import io.holzfa.bloom.entityTree.EntityTree


data class ModuleData(
    val path: IdentifierPath,
    val declarations: EntityList,
    override val pos: TextRange
): DeclarationData {
    override fun view(id: EntityId, tree: EntityTree) = ModuleView(id, tree)
}
class ModuleView(id: EntityId, tree: EntityTree): DeclarationView<ModuleData>(id, tree) {
    val path get() = data.path
    val declarations get() = data.declarations.map { tree.view<DeclarationView<*>>(it) }
}
