package io.holzfa.bloom.parser.builtin.builtin.nodes.declarations

import io.holzfa.bloom.TextRange
import io.holzfa.bloom.parser.builtin.DeclarationData
import io.holzfa.bloom.parser.builtin.DeclarationView
import io.holzfa.bloom.parser.builtin.builtin.nodes.BlockView
import io.holzfa.bloom.parser.builtin.builtin.nodes.Modifier
import io.holzfa.bloom.parser.builtin.builtin.nodes.ParameterView
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityList
import io.holzfa.bloom.entityTree.EntityTree


data class ConstructorData(
    val modifiers: Set<Modifier>,
    val parameters: EntityList?,
    val body: EntityId?,
    override val pos: TextRange
): DeclarationData {
    override fun view(id: EntityId, tree: EntityTree) = ConstructorView(id, tree)
}
class ConstructorView(id: EntityId, tree: EntityTree): DeclarationView<ConstructorData>(id, tree) {
    val modifiers get() = data.modifiers
    val parameters get() = data.parameters?.map { tree.view<ParameterView>(it) }
    val body get() = data.body?.let { tree.view<BlockView>(it) }
}
