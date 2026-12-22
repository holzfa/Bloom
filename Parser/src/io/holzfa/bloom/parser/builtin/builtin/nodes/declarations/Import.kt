package io.holzfa.bloom.parser.builtin.builtin.nodes.declarations

import io.holzfa.bloom.TextRange
import io.holzfa.bloom.parser.builtin.DeclarationData
import io.holzfa.bloom.parser.builtin.DeclarationView
import io.holzfa.bloom.parser.builtin.builtin.nodes.IdentifierPath
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTree

data class ImportData(
    val path: IdentifierPath,
    val selection: List<String>?,
    override val pos: TextRange
): DeclarationData {
    override fun view(id: EntityId, tree: EntityTree) = ImportView(id, tree)
}
class ImportView(id: EntityId, tree: EntityTree): DeclarationView<ImportData>(id, tree) {
    val path get() = data.path
    val selection get() = data.selection
}
