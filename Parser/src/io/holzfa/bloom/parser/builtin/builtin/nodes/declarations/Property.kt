package io.holzfa.bloom.parser.builtin.builtin.nodes.declarations

import io.holzfa.bloom.TextRange
import io.holzfa.bloom.parser.builtin.DeclarationData
import io.holzfa.bloom.parser.builtin.DeclarationView
import io.holzfa.bloom.parser.builtin.ExpressionView
import io.holzfa.bloom.parser.builtin.builtin.nodes.ComplexNameView
import io.holzfa.bloom.parser.builtin.builtin.nodes.Modifier
import io.holzfa.bloom.parser.builtin.builtin.nodes.PropertyAccessorView
import io.holzfa.bloom.parser.builtin.TypeView
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTree


data class PropertyData(
    val modifiers: Set<Modifier>,
    val name: EntityId?,
    val type: EntityId?,
    val getter: EntityId?,
    val setter: EntityId?,
    val initializer: EntityId?,
    override val pos: TextRange
): DeclarationData {
    override fun view(id: EntityId, tree: EntityTree) = PropertyView(id, tree)
}
class PropertyView(id: EntityId, tree: EntityTree): DeclarationView<PropertyData>(id, tree) {
    val modifiers get() = data.modifiers
    val name get() = data.name?.let { tree.view<ComplexNameView<*>>(it) }
    val type get() = data.type?.let { tree.view<TypeView<*>>(it) }
    val getter get() = data.getter?.let { tree.view<PropertyAccessorView>(it) }
    val setter get() = data.setter?.let { tree.view<PropertyAccessorView>(it) }
    val initializer get() = data.initializer?.let { tree.view<ExpressionView<*>>(it) }
}
