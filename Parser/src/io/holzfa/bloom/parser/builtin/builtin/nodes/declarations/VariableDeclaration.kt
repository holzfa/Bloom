package io.holzfa.bloom.parser.builtin.builtin.nodes.declarations

import io.holzfa.bloom.TextRange
import io.holzfa.bloom.parser.builtin.DeclarationData
import io.holzfa.bloom.parser.builtin.DeclarationView
import io.holzfa.bloom.parser.builtin.ExpressionView
import io.holzfa.bloom.parser.builtin.builtin.nodes.Modifier
import io.holzfa.bloom.parser.builtin.TypeView
import io.holzfa.bloom.parser.builtin.builtin.nodes.VariableModifier
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTree


data class VariableDeclarationData(
    val modifiers: Set<Modifier>,
    val kind: VariableModifier,
    val name: String,
    val type: EntityId?,
    val initializer: EntityId?,
    override val pos: TextRange
): DeclarationData {
    override fun view(id: EntityId, tree: EntityTree) = VariableDeclarationView(id, tree)
}
class VariableDeclarationView(id: EntityId, tree: EntityTree): DeclarationView<VariableDeclarationData>(id, tree) {
    val modifiers get() = data.modifiers
    val kind get() = data.kind
    val name get() = data.name
    val type get() = data.type?.let { tree.view<TypeView<*>>(it) }
    val initializer get() = data.initializer?.let { tree.view<ExpressionView<*>>(it) }
}
